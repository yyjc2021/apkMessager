package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlZ */
/* loaded from: classes6.dex */
public final class C24796BlZ extends C1H4 {
    public Parcelable A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public C26999CnB A03;
    public SharedAlbumsViewState A04;
    public MigColorScheme A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24773BlC c24773BlC;
        int iIntValue = this.A06.intValue();
        if (iIntValue == 0) {
            FbUserSession fbUserSession = this.A01;
            ThreadKey threadKey = this.A02;
            MigColorScheme migColorScheme = this.A05;
            String str = this.A08;
            String str2 = this.A07;
            Parcelable parcelable = this.A00;
            String str3 = this.A09;
            C26999CnB c26999CnB = this.A03;
            AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, str);
            AbstractC22361AkM.A0z(5, str2, str3, c26999CnB);
            C24773BlC c24773BlC2 = new C24773BlC();
            c24773BlC2.A01 = fbUserSession;
            c24773BlC2.A02 = threadKey;
            c24773BlC2.A04 = migColorScheme;
            c24773BlC2.A06 = str;
            c24773BlC2.A05 = str2;
            c24773BlC2.A00 = parcelable;
            c24773BlC2.A07 = str3;
            c24773BlC2.A03 = c26999CnB;
            c24773BlC2.A08 = false;
            c24773BlC = c24773BlC2;
        } else if (iIntValue == 1) {
            FbUserSession fbUserSession2 = this.A01;
            ThreadKey threadKey2 = this.A02;
            MigColorScheme migColorScheme2 = this.A05;
            String str4 = this.A08;
            String str5 = this.A07;
            Parcelable parcelable2 = this.A00;
            String str6 = this.A09;
            C26999CnB c26999CnB2 = this.A03;
            AbstractC93764aE.A0k(1, fbUserSession2, migColorScheme2, str4);
            AbstractC22361AkM.A0z(5, str5, str6, c26999CnB2);
            C24773BlC c24773BlC3 = new C24773BlC();
            c24773BlC3.A01 = fbUserSession2;
            c24773BlC3.A02 = threadKey2;
            c24773BlC3.A04 = migColorScheme2;
            c24773BlC3.A06 = str4;
            c24773BlC3.A05 = str5;
            c24773BlC3.A00 = parcelable2;
            c24773BlC3.A07 = str6;
            c24773BlC3.A03 = c26999CnB2;
            c24773BlC3.A08 = true;
            c24773BlC = c24773BlC3;
        } else {
            if (iIntValue != 2) {
                return new C24870Bml();
            }
            FbUserSession fbUserSession3 = this.A01;
            Parcelable parcelable3 = this.A00;
            MigColorScheme migColorScheme3 = this.A05;
            C26999CnB c26999CnB3 = this.A03;
            SharedAlbumsViewState sharedAlbumsViewState = this.A04;
            AbstractC93764aE.A0k(1, fbUserSession3, migColorScheme3, c26999CnB3);
            C24548BhZ c24548BhZ = new C24548BhZ();
            c24548BhZ.A01 = fbUserSession3;
            c24548BhZ.A00 = parcelable3;
            c24548BhZ.A04 = migColorScheme3;
            c24548BhZ.A02 = c26999CnB3;
            c24548BhZ.A03 = sharedAlbumsViewState;
            c24773BlC = c24548BhZ;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24773BlC;
    }
}
