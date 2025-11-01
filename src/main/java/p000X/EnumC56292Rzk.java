package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Rzk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56292Rzk implements InterfaceC60122U8z {
    public static final /* synthetic */ EnumC56292Rzk[] A00;
    public static final EnumC56292Rzk A01;

    static {
        EnumC56292Rzk enumC56292Rzk = new EnumC56292Rzk();
        A01 = enumC56292Rzk;
        A00 = new EnumC56292Rzk[]{enumC56292Rzk};
    }

    public static void A00(InterfaceC60122U8z interfaceC60122U8z, AtomicReference atomicReference) {
        if (interfaceC60122U8z == null) {
            throw AnonymousClass001.A0R("d is null");
        }
        if (C1GT.A00(atomicReference, null, interfaceC60122U8z)) {
            return;
        }
        interfaceC60122U8z.dispose();
        if (atomicReference.get() != A01) {
            AbstractC57730SuB.A00(new C56853SYv("Disposable already set!"));
        }
    }

    public static void A01(AtomicReference atomicReference) {
        InterfaceC60122U8z interfaceC60122U8z;
        Object obj = atomicReference.get();
        EnumC56292Rzk enumC56292Rzk = A01;
        if (obj == enumC56292Rzk || (interfaceC60122U8z = (InterfaceC60122U8z) atomicReference.getAndSet(enumC56292Rzk)) == enumC56292Rzk || interfaceC60122U8z == null) {
            return;
        }
        interfaceC60122U8z.dispose();
    }

    public static boolean A02(InterfaceC60122U8z interfaceC60122U8z, InterfaceC60122U8z interfaceC60122U8z2) {
        Throwable c56853SYv;
        if (interfaceC60122U8z2 == null) {
            c56853SYv = AnonymousClass001.A0R("next is null");
        } else {
            if (interfaceC60122U8z == null) {
                return true;
            }
            interfaceC60122U8z2.dispose();
            c56853SYv = new C56853SYv("Disposable already set!");
        }
        AbstractC57730SuB.A00(c56853SYv);
        return false;
    }

    public static EnumC56292Rzk valueOf(String str) {
        return (EnumC56292Rzk) Enum.valueOf(EnumC56292Rzk.class, str);
    }

    public static EnumC56292Rzk[] values() {
        return (EnumC56292Rzk[]) A00.clone();
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
    }
}
