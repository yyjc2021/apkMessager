package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HTV implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2109$t;
    public final Object A00;
    public final Object A01;

    public HTV(Object obj, Object obj2, int i) {
        this.f2109$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        C40153J2s c40153J2s;
        int i;
        switch (this.f2109$t) {
            case 0:
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                JA4 ja4 = new JA4();
                ja4.A00 = fbUserSession;
                ja4.A01 = C273518x.A00(65574);
                c40153J2s = ja4;
                break;
            case 1:
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                C40984JaE c40984JaE = new C40984JaE();
                c40984JaE.A00 = fbUserSession2;
                c40984JaE.A02 = AbstractC22354AkF.A0U(context);
                c40984JaE.A01 = C273518x.A00(115091);
                c40153J2s = c40984JaE;
                break;
            case 2:
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                Context context2 = (Context) this.A00;
                C40153J2s c40153J2s2 = new C40153J2s();
                c40153J2s2.A01 = fbUserSession3;
                c40153J2s2.A00 = context2;
                c40153J2s = c40153J2s2;
                break;
            case 3:
                i = 100793;
                return C28231Dh.A01((Context) this.A01, i);
            case 4:
                i = 67679;
                return C28231Dh.A01((Context) this.A01, i);
            default:
                i = 114881;
                return C28231Dh.A01((Context) this.A01, i);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40153J2s;
    }
}
