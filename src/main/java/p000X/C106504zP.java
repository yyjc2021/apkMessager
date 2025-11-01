package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.deadcode.DeadCodeConfigSync;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.io.File;

/* renamed from: X.4zP */
/* loaded from: classes4.dex */
public final class C106504zP implements InterfaceC93454Zf {
    public static final String __redex_internal_original_name = "DeadCodeUploadConditionalWorkerInfo";
    public InterfaceC76673fl A00;
    public final InterfaceC12750aj A04 = new C187298rX(this, 5);
    public final C0M4 A02 = new C271818c(49193);
    public final C0M4 A03 = C273518x.A00(131091);
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 66026);

    public C106504zP(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    @Override // p000X.InterfaceC93454Zf
    public InterfaceC12750aj Afg() {
        return this.A04;
    }

    @Override // p000X.InterfaceC93454Zf
    public long AuI(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A03;
        InterfaceC88924Cq interfaceC88924Cq = (InterfaceC88924Cq) c0m4.get();
        C1DO c1do = C1DO.A0A;
        if (((MobileConfigUnsafeContext) interfaceC88924Cq).AcD(c1do, 36311315672796173L)) {
            return 7200000L;
        }
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxU(c1do, 36592103455064565L) * 60000;
    }

    @Override // p000X.InterfaceC93454Zf
    public C53582a8 B7b() {
        return AbstractC93734aB.A0P(264489761323070L);
    }

    @Override // p000X.InterfaceC93454Zf
    public C106134yn BAc(FbUserSession fbUserSession) {
        C0M4 c0m4 = this.A03;
        EnumC106114yl enumC106114yl = (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AcD(C1DO.A0A, 36311315672796173L) && C18N.A1X(C18N.A0N(c0m4), 36311315673648143L)) ? EnumC106114yl.FOREGROUND_OR_BACKGROUND : EnumC106114yl.BACKGROUND;
        C106094yj c106094yj = new C106094yj();
        C106094yj.A00(c106094yj, enumC106114yl);
        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
        C106094yj.A00(c106094yj, EnumC106204yu.A01);
        return c106094yj.A01();
    }

    @Override // p000X.InterfaceC93454Zf
    public AnonymousClass501 BL6() {
        C0M4 c0m4 = this.A03;
        return (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AcD(C1DO.A0A, 36311315672796173L) && C18N.A1X(C18N.A0N(c0m4), 36311315673648143L)) ? AnonymousClass501.INTERVAL : AnonymousClass501.STATE_CHANGE;
    }

    @Override // p000X.InterfaceC93454Zf
    public boolean D7l(FbUserSession fbUserSession) {
        boolean z;
        boolean z2;
        File fileA00;
        String[] list;
        C0M4 c0m4 = this.A02;
        DeadCodeConfigSync deadCodeConfigSync = (DeadCodeConfigSync) c0m4.get();
        synchronized (deadCodeConfigSync) {
            z = deadCodeConfigSync.A00;
        }
        if (z) {
            return true;
        }
        DeadCodeConfigSync deadCodeConfigSync2 = (DeadCodeConfigSync) c0m4.get();
        synchronized (deadCodeConfigSync2) {
            z2 = deadCodeConfigSync2.A01;
        }
        if (z2) {
            return true;
        }
        Context context = (Context) this.A01.get();
        return C0OK.A01(context) && (fileA00 = C0OK.A00(context)) != null && (list = fileA00.list()) != null && list.length > 0;
    }

    @Override // p000X.InterfaceC93454Zf
    public String getFriendlyName() {
        return __redex_internal_original_name;
    }
}
