package p000X;

import java.io.Serializable;
import java.lang.reflect.Method;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Lt */
/* loaded from: classes.dex */
public abstract class AbstractC09620Lt implements InterfaceC09350Kg, C0Mb, Serializable {
    public final InterfaceC09350Kg completion;

    public abstract Object invokeSuspend(Object obj);

    @Override // p000X.InterfaceC09350Kg
    public final void resumeWith(Object obj) {
        InterfaceC09350Kg interfaceC09350Kg = this;
        while (true) {
            AbstractC09620Lt abstractC09620Lt = (AbstractC09620Lt) interfaceC09350Kg;
            InterfaceC09350Kg interfaceC09350Kg2 = abstractC09620Lt.completion;
            if (interfaceC09350Kg2 == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            try {
                obj = abstractC09620Lt.invokeSuspend(obj);
                if (obj == C0AY.A02) {
                    return;
                }
            } catch (Throwable th) {
                obj = new C0AK(th);
            }
            abstractC09620Lt.releaseIntercepted();
            if (!(interfaceC09350Kg2 instanceof AbstractC09620Lt)) {
                interfaceC09350Kg2.resumeWith(obj);
                return;
            }
            interfaceC09350Kg = interfaceC09350Kg2;
        }
    }

    public InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        throw AnonymousClass001.A0q("create(Any?;Continuation) has not been overridden");
    }

    public C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.completion;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }

    public final InterfaceC09350Kg getCompletion() {
        return this.completion;
    }

    public void releaseIntercepted() {
    }

    public AbstractC09620Lt(InterfaceC09350Kg interfaceC09350Kg) {
        this.completion = interfaceC09350Kg;
    }

    public StackTraceElement getStackTraceElement() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        int iIntValue;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        Integer num;
        Class<?> cls = getClass();
        DebugMetadata debugMetadata = (DebugMetadata) cls.getAnnotation(DebugMetadata.class);
        if (debugMetadata == null) {
            return null;
        }
        int iM492v = debugMetadata.m492v();
        if (iM492v > 1) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0q("Debug metadata version mismatch. Expected: ", ", got ", ". Please update the Kotlin standard library.", 1, iM492v));
        }
        try {
            Object obj = AnonymousClass001.A0r(cls, "label").get(this);
            iIntValue = ((!(obj instanceof Integer) || (num = (Integer) obj) == null) ? 0 : num.intValue()) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue < 0 ? -1 : debugMetadata.m490l()[iIntValue];
        AnonymousClass172 anonymousClass172 = AnonymousClass171.A00;
        if (anonymousClass172 == null) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("getModule", null);
                Method declaredMethod2 = cls.getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null);
                Method declaredMethod3 = cls.getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null);
                anonymousClass172 = new AnonymousClass172();
                anonymousClass172.A01 = declaredMethod;
                anonymousClass172.A00 = declaredMethod2;
                anonymousClass172.A02 = declaredMethod3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass171.A00 = anonymousClass172;
            } catch (Exception unused2) {
                anonymousClass172 = AnonymousClass171.A01;
                AnonymousClass171.A00 = anonymousClass172;
            }
        }
        String str = null;
        if (anonymousClass172 != AnonymousClass171.A01 && (method = anonymousClass172.A01) != null && (objInvoke = method.invoke(cls, null)) != null && (method2 = anonymousClass172.A00) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = anonymousClass172.A02;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        return new StackTraceElement(str == null ? debugMetadata.m488c() : AbstractC10760Rg.A0b(str, debugMetadata.m488c(), '/'), debugMetadata.m491m(), debugMetadata.m489f(), i);
    }

    public String toString() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = AnonymousClass001.A0Y(this);
        }
        return AnonymousClass001.A0b(stackTraceElement, sbA0k);
    }

    public InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        throw AnonymousClass001.A0q("create(Continuation) has not been overridden");
    }
}
