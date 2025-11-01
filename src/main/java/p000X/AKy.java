package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AKy implements InterfaceC22206Ahh {
    public Uri A00;
    public AbstractC90674Kz A01;
    public EnumC113145Sj A02;
    public String A03;

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 2);
        EnumC113145Sj enumC113145Sj = this.A02;
        String str = this.A03;
        C24750yX.A0G(enumC113145Sj, 1);
        C24750yX.A0G(str, 2);
        C195569Kd c195569Kd = new C195569Kd();
        c195569Kd.A01 = enumC113145Sj;
        c195569Kd.A02 = str;
        c195569Kd.A00 = c1gb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195569Kd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C195929Ln c195929Ln;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c1gb, 2);
        int iA04 = AbstractC165627oS.A04(c41681s6.A0C);
        EnumC113145Sj enumC113145Sj = this.A02;
        AbstractC57694StU abstractC57694StU = AbstractC57694StU.$redex_init_class;
        int iOrdinal = enumC113145Sj.ordinal();
        if (iOrdinal == 11) {
            float f = iA04;
            String str = this.A03;
            C28u c28u = C28u.FLEX_START;
            Uri uri = this.A00;
            C18O.A1O(str, 4, uri);
            C195929Ln c195929Ln2 = new C195929Ln();
            c195929Ln2.A02 = fbUserSession;
            c195929Ln2.A03 = c1gb;
            c195929Ln2.A00 = f;
            c195929Ln2.A05 = str;
            c195929Ln2.A04 = c28u;
            c195929Ln2.A01 = uri;
            c195929Ln = c195929Ln2;
        } else if (iOrdinal == 10) {
            float f2 = iA04;
            String str2 = this.A03;
            C28u c28u2 = C28u.FLEX_START;
            Uri uri2 = this.A00;
            C18O.A1N(str2, 3, uri2);
            C9LW c9lw = new C9LW();
            c9lw.A02 = c1gb;
            c9lw.A00 = f2;
            c9lw.A04 = str2;
            c9lw.A03 = c28u2;
            c9lw.A01 = uri2;
            c195929Ln = c9lw;
        } else if (iOrdinal == 12) {
            float f3 = iA04;
            String str3 = this.A03;
            C28u c28u3 = C28u.FLEX_START;
            Uri uri3 = this.A00;
            C18O.A1O(str3, 4, uri3);
            C195909Ll c195909Ll = new C195909Ll();
            c195909Ll.A02 = fbUserSession;
            c195909Ll.A03 = c1gb;
            c195909Ll.A00 = f3;
            c195909Ll.A05 = str3;
            c195909Ll.A04 = c28u3;
            c195909Ll.A01 = uri3;
            c195929Ln = c195909Ll;
        } else {
            if (iOrdinal != 9) {
                return c1gb;
            }
            String str4 = this.A03;
            AbstractC90674Kz abstractC90674Kz = this.A01;
            C28u c28u4 = C28u.FLEX_START;
            Uri uri4 = this.A00;
            C18O.A1M(str4, 3, abstractC90674Kz);
            C24750yX.A0G(uri4, 6);
            C195919Lm c195919Lm = new C195919Lm();
            c195919Lm.A01 = fbUserSession;
            c195919Lm.A03 = c1gb;
            c195919Lm.A05 = str4;
            c195919Lm.A02 = abstractC90674Kz;
            c195919Lm.A04 = c28u4;
            c195919Lm.A00 = uri4;
            c195929Ln = c195919Lm;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195929Ln;
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        return ((C8ZJ) C272118f.A01(68570)).A02(this.A03);
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
        C24750yX.A0G(view, 1);
        if (this.A02 == EnumC113145Sj.A09) {
            AbstractC90674Kz abstractC90674Kz = this.A01;
            C24750yX.A0C(view.getContext());
            ((C136286aA) AbstractC93744aC.A0e(abstractC90674Kz, 65929)).A01(view);
        }
    }
}
