package p000X;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonMerge;
import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver;
import com.fasterxml.jackson.databind.annotation.JsonTypeResolver;
import com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder;
import java.io.Serializable;

/* renamed from: X.1kZ */
/* loaded from: classes2.dex */
public final class C38001kZ extends AbstractC72713Vx implements Serializable {
    public static final long serialVersionUID = 1;
    public transient C38031km A00 = new C38031km(48, 48);
    public boolean _cfgConstructorPropertiesImpliesCreator = true;
    public static final Class[] A02 = {JsonSerialize.class, JsonView.class, JsonFormat.class, JsonTypeInfo.class, JsonRawValue.class, JsonUnwrapped.class, JsonBackReference.class, JsonManagedReference.class};
    public static final Class[] A01 = {JsonDeserialize.class, JsonView.class, JsonFormat.class, JsonTypeInfo.class, JsonUnwrapped.class, JsonBackReference.class, JsonManagedReference.class, JsonMerge.class};

    static {
        try {
            AbstractC38011kk abstractC38011kk = AbstractC38011kk.$redex_init_class;
        } catch (Throwable th) {
            C38021kl.A00(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0029  */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.4ZJ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4ZJ A00(AbstractC63372to abstractC63372to, C3K1 c3k1, C38001kZ c38001kZ) {
        StdTypeResolverBuilder stdTypeResolverBuilder;
        Class cls;
        C72693Vv c72693VvA0D = c38001kZ.A0D(c3k1);
        JsonTypeResolver jsonTypeResolver = (JsonTypeResolver) c3k1.A07(JsonTypeResolver.class);
        if (jsonTypeResolver != null) {
            if (c72693VvA0D != null) {
                stdTypeResolverBuilder = (C4ZJ) C38991mN.A03(jsonTypeResolver.value(), abstractC63372to.A07());
                JsonTypeIdResolver jsonTypeIdResolver = (JsonTypeIdResolver) c3k1.A07(JsonTypeIdResolver.class);
                InterfaceC55923RsT interfaceC55923RsT = jsonTypeIdResolver != null ? (InterfaceC55923RsT) C38991mN.A03(jsonTypeIdResolver.value(), abstractC63372to.A07()) : null;
                if (c72693VvA0D._inclusionType == PeW.EXTERNAL_PROPERTY && (c3k1 instanceof C38381lL)) {
                    c72693VvA0D = c72693VvA0D.A01(PeW.PROPERTY);
                }
                cls = c72693VvA0D._defaultImpl;
                if (cls != null && cls != AbstractC69113Ej.class && !cls.isAnnotation()) {
                    c72693VvA0D = c72693VvA0D.A02(cls);
                }
                StdTypeResolverBuilder stdTypeResolverBuilder2 = stdTypeResolverBuilder;
                stdTypeResolverBuilder2._customIdResolver = interfaceC55923RsT;
                StdTypeResolverBuilder.A02(c72693VvA0D, stdTypeResolverBuilder2);
                return stdTypeResolverBuilder;
            }
            return null;
        }
        if (c72693VvA0D != null) {
            if (c72693VvA0D._idType == PfH.NONE) {
                return StdTypeResolverBuilder.A01();
            }
            StdTypeResolverBuilder stdTypeResolverBuilder3 = new StdTypeResolverBuilder();
            stdTypeResolverBuilder3._typeIdVisible = false;
            StdTypeResolverBuilder.A02(c72693VvA0D, stdTypeResolverBuilder3);
            stdTypeResolverBuilder = stdTypeResolverBuilder3;
            JsonTypeIdResolver jsonTypeIdResolver2 = (JsonTypeIdResolver) c3k1.A07(JsonTypeIdResolver.class);
            if (jsonTypeIdResolver2 != null) {
            }
            if (c72693VvA0D._inclusionType == PeW.EXTERNAL_PROPERTY) {
                c72693VvA0D = c72693VvA0D.A01(PeW.PROPERTY);
            }
            cls = c72693VvA0D._defaultImpl;
            if (cls != null) {
                c72693VvA0D = c72693VvA0D.A02(cls);
            }
            StdTypeResolverBuilder stdTypeResolverBuilder22 = stdTypeResolverBuilder;
            stdTypeResolverBuilder22._customIdResolver = interfaceC55923RsT;
            StdTypeResolverBuilder.A02(c72693VvA0D, stdTypeResolverBuilder22);
            return stdTypeResolverBuilder;
        }
        return null;
    }

    public static boolean A01(AbstractC38111ku abstractC38111ku, Class cls) {
        if (abstractC38111ku._class.isPrimitive()) {
            return abstractC38111ku._class == C38991mN.A01(cls);
        }
        return cls.isPrimitive() && cls == C38991mN.A01(abstractC38111ku._class);
    }

    public static boolean A02(Class cls, Class cls2) {
        if (cls.isPrimitive()) {
            if (cls == C38991mN.A01(cls2)) {
                return true;
            }
        } else if (cls2.isPrimitive() && cls2 == C38991mN.A01(cls)) {
            return true;
        }
        return false;
    }

    public Object readResolve() {
        if (this.A00 == null) {
            this.A00 = new C38031km(48, 48);
        }
        return this;
    }
}
