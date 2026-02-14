package ir.enrolli.model.entity;


import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.proxy.HibernateProxy;

import java.time.Instant;

/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 1:15 PM
 */
@Getter
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Version
    private Long version;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;


    @Column(nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;

        Class<?> thisClass = getClassWithoutProxy(this);
        Class<?> otherClass = getClassWithoutProxy(obj);
        if (thisClass != otherClass) return false;

        BaseEntity other = (BaseEntity) obj;
        return id != null && id.equals(other.id);
    }

    private Class<?> getClassWithoutProxy(Object object) {
        if (object instanceof HibernateProxy proxy) {
            return proxy.getHibernateLazyInitializer().getPersistentClass();
        }
        return object.getClass();
    }

    @Override
    public final int hashCode() {
        return getClassWithoutProxy(this).hashCode();
    }
}
