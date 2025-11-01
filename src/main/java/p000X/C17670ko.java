package p000X;

import com.facebook.common.mindeputils.IVerboseDebuggable;

/* renamed from: X.0ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17670ko extends AbstractC15570fV implements IVerboseDebuggable {
    public static final C17820l4 A02 = C17820l4.A03(C17670ko.class, new Class[]{Throwable.class, EnumC17660kn.class}, 10);
    public EnumC17660kn A00;
    public Throwable A01;

    @Override // p000X.InterfaceC15560fU
    public void Clg() {
        this.A01 = null;
        this.A00 = EnumC17660kn.A04;
    }

    @Override // p000X.AbstractC15570fV
    public void A03(int i, Object obj, Object obj2) {
        A00((Throwable) obj, (EnumC17660kn) obj2);
    }

    public String toString() {
        Throwable th = this.A01;
        AnonymousClass066.A01(th, "This class has been cleaned or is not inited");
        return th == null ? "Error! No Throwable Given!!!" : AbstractC10760Rg.A0x("Err ", AnonymousClass001.A0Y(th), ": ", th.getMessage());
    }

    public C17670ko(Throwable th, EnumC17660kn enumC17660kn) {
        this();
        A00(th, enumC17660kn);
    }

    private void A00(Throwable th, EnumC17660kn enumC17660kn) {
        AnonymousClass066.A00(th);
        this.A01 = th;
        AnonymousClass066.A00(enumC17660kn);
        this.A00 = enumC17660kn;
    }

    public C17670ko() {
        super(true);
        this.A01 = null;
        EnumC17660kn enumC17660kn = EnumC17660kn.A04;
        this.A00 = enumC17660kn;
        this.A01 = null;
        this.A00 = enumC17660kn;
    }
}
