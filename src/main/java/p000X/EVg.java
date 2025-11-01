package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EVg extends C62082rd {
    public static final String __redex_internal_original_name = "FullLocalScoresFragment";
    public FbUserSession A00;
    public LithoView A01;
    public LithoView A02;
    public C36051h5 A03;
    public C36601i2 A04;
    public C33740Fup A05;
    public C36571hz A07;
    public MigColorScheme A08;
    public C33049Fj6 A09;
    public final C0M4 A0C = new C27801Bb(this, 132499);
    public final C0M4 A0D = ECF.A0V(this, 67082);
    public final C36821iQ A0A = new EXl(this, 0);
    public final Map A0B = ECF.A0E(0);
    public EnumC36231hP A06 = EnumC36231hP.A0B;

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(EVg eVg) {
        int iIndexOf;
        LithoView lithoView = eVg.A01;
        C22957AuU c22957AuUA05 = C22945AuI.A05(lithoView.A0A);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        FbUserSession fbUserSessionA09 = ECJ.A09(eVg);
        EnumC36231hP enumC36231hP = eVg.A06;
        C36241hQ c36241hQ = (C36241hQ) C1C7.A04(fbUserSessionA09, 67889);
        C24750yX.A0G(enumC36231hP, 0);
        C36601i2 c36601i2 = (C36601i2) c36241hQ.A01.get(enumC36231hP);
        if (c36601i2 != null) {
            String str = c36601i2.A02;
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A08(eVg.getContext().getResources().getString(2132027535));
            c1083656wA0c.A02 = AbstractC22743Aqr.A00(str);
            c1083656wA0c.A05 = new Gv7(eVg, str);
            AbstractC22354AkF.A1V(c1083656wA0c, builderA0x);
            int i = 0;
            while (true) {
                ImmutableList immutableList = c36601i2.A01;
                if (i >= immutableList.size()) {
                    break;
                }
                C38261l9 c38261l9 = (C38261l9) immutableList.get(i);
                C27650CzL c27650CzL = new C27650CzL();
                EnumC38231l6 enumC38231l6 = c38261l9.A02;
                User user = enumC38231l6 == EnumC38231l6.A06 ? (User) eVg.A0B.get(c38261l9.A04) : null;
                C36571hz c36571hz = eVg.A07;
                String str2 = c38261l9.A04;
                c27650CzL.A04(c36571hz.A0O(ImmutableList.m411of((Object) C18N.A0a(str2)), false));
                c27650CzL.A06(user != null ? AbstractC22353AkE.A0z(user) : str2);
                c27650CzL.A05(AbstractC165617oR.A0t(eVg.getContext().getResources(), enumC38231l6.name(), str2, 2132027537));
                Resources resources = eVg.getContext().getResources();
                Float fValueOf = Float.valueOf(((C4LD) c38261l9).A00);
                String strSubstring = c38261l9.A00;
                if (strSubstring != null && (iIndexOf = strSubstring.indexOf(44)) != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                c27650CzL.A02 = AbstractC22743Aqr.A00(AbstractC165617oR.A0t(resources, fValueOf, strSubstring, 2132027538));
                i++;
                c27650CzL.A02(AbstractC26528CfC.A00(null, eVg.A08, String.valueOf(i), ""));
                Gv3 gv3 = new Gv3(3, eVg, c38261l9, user);
                Gv8 gv8 = new Gv8(eVg, c38261l9, 0);
                c27650CzL.A05 = gv3;
                c27650CzL.A06 = gv8;
                builderA0x.add((Object) c27650CzL.A00());
            }
        }
        c22957AuUA05.A2O(builderA0x.build());
        c22957AuUA05.A0K();
        c22957AuUA05.A0D();
        lithoView.A10(c22957AuUA05.A01);
    }

    public static void A02(EVg eVg, String str) {
        if (Platform.stringIsNullOrEmpty(str)) {
            return;
        }
        ((ClipboardManager) eVg.A0C.get()).setPrimaryClip(ClipData.newPlainText("Text", str));
        ((C93834aM) eVg.A0D.get()).A03(eVg.A01, eVg.A08, AbstractC93744aC.A05(eVg).getString(2132027536));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A08 = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        this.A09 = (C33049Fj6) AbstractC272018e.A05(99553);
        this.A07 = (C36571hz) C1C7.A04(this.A00, 67147);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && bundle2.getSerializable("param_score_type") != null) {
            this.A06 = (EnumC36231hP) this.mArguments.getSerializable("param_score_type");
        }
        EnumC36231hP enumC36231hP = this.A06;
        C36241hQ c36241hQ = (C36241hQ) C1C7.A04(this.A00, 67889);
        C24750yX.A0G(enumC36231hP, 0);
        this.A04 = (C36601i2) c36241hQ.A01.get(enumC36231hP);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(463952293);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(getContext());
        AbstractC22355AkG.A15(customLinearLayout, -1);
        customLinearLayout.setOrientation(1);
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A02 = lithoView;
        customLinearLayout.addView(lithoView, new ViewGroup.LayoutParams(-1, -2));
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A01 = lithoView2;
        customLinearLayout.addView(lithoView2, new ViewGroup.LayoutParams(-1, -1));
        C0DX.A08(-1040132309, iA02);
        return customLinearLayout;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A02;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
        c93934aXA0X.A2X(this.A06.loggingName);
        c93934aXA0X.A2T(this.A08);
        c93934aXA0X.A2P();
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2V(GwU.A00(this, 7));
        AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
        ECF.A1L(this.A01, this.A08);
        C36601i2 c36601i2 = this.A04;
        if (c36601i2 != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = c36601i2.A01.iterator();
            while (it.hasNext()) {
                C4LD c4ld = (C4LD) it.next();
                if (c4ld.A02 == EnumC38231l6.A06) {
                    builder.add((Object) c4ld.A04);
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C36021h2 c36021h2 = (C36021h2) C272118f.A01(99344);
            FbUserSession fbUserSession = this.A00;
            Preconditions.checkNotNull(fbUserSession);
            C36051h5 c36051h5A03 = c36021h2.A03(fbUserSession, immutableListBuild, immutableListBuild.size());
            this.A03 = c36051h5A03;
            c36051h5A03.A01 = this.A0A;
            c36051h5A03.A0A();
        }
    }
}
