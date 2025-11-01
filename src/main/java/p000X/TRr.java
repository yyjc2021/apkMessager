package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRr {
    public static final SfR A0E;
    public static final SfR A0F;
    public boolean A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final SfR A05;
    public final C58424TEs A06;
    public final C27575Cxt A07;
    public final C6Z0 A08;
    public final SHS A09;
    public final TLN A0A;
    public final Context A0B;
    public final InterfaceC89444Fd A0C;
    public final C58342TAq A0D;

    static {
        EnumC56753SUn enumC56753SUn = EnumC56753SUn.A02;
        Set setSingleton = Collections.singleton(enumC56753SUn);
        C24750yX.A0C(setSingleton);
        EnumC56753SUn enumC56753SUn2 = EnumC56753SUn.A03;
        Set setSingleton2 = Collections.singleton(enumC56753SUn2);
        C24750yX.A0C(setSingleton2);
        SfR sfR = new SfR();
        sfR.A01 = setSingleton;
        sfR.A00 = setSingleton2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0E = sfR;
        Set setSingleton3 = Collections.singleton(enumC56753SUn2);
        C24750yX.A0C(setSingleton3);
        Set setSingleton4 = Collections.singleton(enumC56753SUn);
        C24750yX.A0C(setSingleton4);
        SfR sfR2 = new SfR();
        sfR2.A01 = setSingleton3;
        sfR2.A00 = setSingleton4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0F = sfR2;
    }

    public TRr(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC89444Fd interfaceC89444Fd) {
        AbstractC22363AkO.A1U(fbUserSession, context, c0x0, interfaceC89444Fd);
        this.A02 = fbUserSession;
        this.A0B = context;
        this.A01 = c0x0;
        this.A0C = interfaceC89444Fd;
        this.A03 = C273318u.A00(101297);
        this.A04 = C27791Ba.A00(context, 131342);
        C58342TAq c58342TAq = new C58342TAq(this);
        this.A0D = c58342TAq;
        AbstractC272018e.A05(115539);
        EnumC39745IuE enumC39745IuE = EnumC39745IuE.A02;
        TLN tln = new TLN();
        tln.A00 = c58342TAq;
        tln.A04 = new C59276TlL(tln);
        tln.A03 = new TlK(tln);
        tln.A08 = new TGP(tln);
        tln.A07 = new TBH(tln);
        tln.A09 = AnonymousClass016.A00(C0RG.A0C, new HU8(17, context, enumC39745IuE, tln));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = tln;
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        C27826D8i c27826D8i = C27826D8i.A00;
        float fA01 = AbstractC066207a.A01(c27826D8i.A01(resources) * (resources.getConfiguration().orientation == 2 ? 0.33333334f : 0.41666666f), 60.0f * resources.getDisplayMetrics().density, 240.0f * resources.getDisplayMetrics().density);
        Resources resources2 = context.getResources();
        C24750yX.A0C(resources2);
        this.A08 = new C6Z0(1.0f, 1.0f, fA01, 1280.0f * resources2.getDisplayMetrics().density);
        Resources resources3 = context.getResources();
        C24750yX.A0C(resources3);
        float fA012 = c27826D8i.A01(resources3);
        SHS shs = new SHS();
        shs.A00 = fA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = shs;
        this.A07 = new C27575Cxt(this);
        this.A05 = AbstractC49292Ff.A00(context) ? A0F : A0E;
        this.A06 = new C58424TEs(this);
    }

    public static final C22560Anf A00(TRr tRr) {
        Fragment fragmentAkg = tRr.A0C.Akg();
        if (fragmentAkg instanceof C22560Anf) {
            return (C22560Anf) fragmentAkg;
        }
        return null;
    }
}
