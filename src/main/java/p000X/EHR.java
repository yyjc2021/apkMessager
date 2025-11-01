package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EHR implements InterfaceC36375HQa {
    public final /* synthetic */ EGJ A00;

    public EHR(EGJ egj) {
        this.A00 = egj;
    }

    @Override // p000X.InterfaceC36375HQa
    public void C2k(View view, String str) {
        Context context;
        String str2;
        MontageBucket montageBucket;
        UserKey userKey;
        EGJ egj = this.A00;
        ECG.A0V(egj).A00("emoji_clicked");
        if (egj.A0b == EnumC143056mU.A05 && (montageBucket = egj.A0S) != null && (userKey = montageBucket.A02) != null) {
            ThreadKey threadKeyA00 = C51S.A00((C51S) egj.A1n.get(), userKey);
            C32974FgS c32974FgS = (C32974FgS) AbstractC272018e.A07(egj.requireContext(), 99188);
            MontageBucket montageBucket2 = egj.A0S;
            Boolean boolValueOf = Boolean.valueOf(((C46M) egj.A1i.get()).BcN(userKey));
            C0M4 c0m4 = egj.A0L;
            String strA00 = c0m4 != null ? ((EIW) c0m4.get()).A00() : "";
            EnumC27841Bf enumC27841Bf = userKey.type;
            EnumC27841Bf enumC27841Bf2 = EnumC27841Bf.FACEBOOK;
            Preconditions.checkArgument(C18O.A1W(enumC27841Bf, enumC27841Bf2));
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A01(enumC27841Bf2, userKey.f3830id);
            MontageBucket montageBucket3 = egj.A0S;
            Preconditions.checkNotNull(montageBucket3);
            c1cpA0g.A0v = montageBucket3.A05;
            User userA11 = ECF.A11(c1cpA0g);
            FbUserSession fbUserSession = egj.A0E;
            Preconditions.checkNotNull(fbUserSession);
            C1E6.A0C(egj.A1h, new H8V(egj, boolValueOf, threadKeyA00, montageBucket2, strA00, 1), c32974FgS.A01(fbUserSession, userA11));
        }
        Preconditions.checkNotNull(egj.A0T, "Clicked reaction, but no message info set");
        C1079354x c1079354x = (C1079354x) egj.A1b.get();
        String str3 = egj.A0T.A0G;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("message_id", str3);
        mapA0w.put(AbstractC76793hO.A00(579), str);
        C1079354x.A00(c1079354x, "montage_light_weight_reaction", mapA0w);
        MontageCard montageCard = egj.A0T;
        long jA02 = (montageCard == null ? 0L : montageCard.A04) - EGJ.A02(egj);
        MontageCard montageCard2 = egj.A0T;
        if (montageCard2 != null && (context = egj.getContext()) != null) {
            FbUserSession fbUserSession2 = egj.A0E;
            Preconditions.checkNotNull(fbUserSession2);
            C32637FSm c32637FSm = (C32637FSm) C1C7.A02(context, fbUserSession2, 101116);
            boolean zEquals = EnumC143056mU.A09.equals(egj.A0b);
            String str4 = egj.A0r;
            Long lValueOf = Long.valueOf(jA02);
            if (str4 != null) {
                HashMultimap hashMultimap = new HashMultimap();
                hashMultimap.Cjv(str, lValueOf);
                FZP fzp = (FZP) C273418w.A0D(c32637FSm.A00);
                if (!hashMultimap.isEmpty()) {
                    Iterator it = hashMultimap.AS3().iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        C24750yX.A0F(entryA13);
                        String str5 = (String) entryA13.getKey();
                        Number number = (Number) entryA13.getValue();
                        EIJ eij = (EIJ) C273418w.A0D(fzp.A03);
                        String str6 = montageCard2.A0G;
                        C24750yX.A0F(str5);
                        C24750yX.A0F(number);
                        eij.A01(number.longValue(), str6, -1L, str5);
                    }
                    GR0.A01(null, montageCard2, "MESSAGE_REACTION", str4, zEquals);
                    ((C51X) C273418w.A0D(fzp.A02)).A02();
                    MontageMetadata montageMetadata = montageCard2.A0A;
                    if (montageMetadata == null || (str2 = montageMetadata.A0I) == null) {
                        str2 = montageCard2.A0G;
                        C24750yX.A0C(str2);
                    }
                    HN2 hn2 = (HN2) C273418w.A0D(fzp.A01);
                    FbUserSession fbUserSession3 = fzp.A00;
                    String str7 = montageCard2.A0G;
                    C24750yX.A0C(str7);
                    hn2.Cke(fbUserSession3, hashMultimap, str7, str2);
                }
            }
        }
        ((EIJ) ECG.A0t(egj.A0N)).A01(jA02, egj.A0T.A0G, C18P.A0D(egj.A1O), str);
        egj.A0W.A04(str);
        egj.A12 = true;
        egj.A0W.A04("");
        EGJ.A0b(egj);
        EGJ.A0Q(view, egj, str);
        egj.A1b();
    }

    @Override // p000X.InterfaceC36375HQa
    public void CIM(Integer num) {
        C30313EHt c30313EHt;
        MontageViewerFragment montageViewerFragment;
        EGJ egj = this.A00;
        if (egj.A0c != null) {
            ECG.A0V(egj).A00("open_message_composer");
            if (egj.A0e != null) {
                C30318EHz c30318EHz = egj.A0i;
                Preconditions.checkNotNull(c30318EHz);
                c30318EHz.A01();
            } else if (C18N.A1X(egj.A23, 72340868605941811L) && (c30313EHt = egj.A0j) != null && c30313EHt.A03 && (montageViewerFragment = egj.A0V) != null && montageViewerFragment.A0X != null) {
                montageViewerFragment.A0V.A06();
            }
            if (egj.A0c != null) {
                EGJ.A05(egj);
                egj.A0c.A00();
            }
            egj.A0c.A08(egj, ECG.A0W(egj).A0X() ? ECG.A0W(egj).A03.A05.getText().toString() : null, num.intValue() != 0 ? "swiped_up_on_story" : "tapped_reply_bar");
        }
        if (egj.A0e != null) {
            C30313EHt c30313EHt2 = egj.A0j;
            if (c30313EHt2 != null) {
                c30313EHt2.A0D.A03();
            }
            egj.A0e.A0B(egj.A0E);
            egj.A0e.A0C(false, true);
        }
    }

    @Override // p000X.InterfaceC36375HQa
    public void CIU() {
        MontageCard montageCard;
        MontageUser montageUser;
        UserKey userKey;
        FhG fhG;
        EGJ egj = this.A00;
        MontageBucket montageBucket = egj.A0S;
        if (((montageBucket == null || (userKey = montageBucket.A02) == null) && ((montageCard = egj.A0T) == null || (montageUser = montageCard.A08) == null || (userKey = montageUser.A01) == null)) || (fhG = egj.A0c) == null) {
            return;
        }
        EHS ehs = (EHS) fhG;
        if (3 - ehs.f1662$t == 0) {
            MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
            montageViewerFragment.mShowsDialog = false;
            MontageViewerFragment.A0g(montageViewerFragment, false);
            MontageViewerFragment.A0Z(montageViewerFragment, userKey);
        }
    }

    @Override // p000X.InterfaceC36375HQa
    public void CRs(float f) {
        EGJ egj = this.A00;
        egj.A02 = C18P.A0D(egj.A1O);
        egj.A11 = C18O.A1T((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)));
        EGJ.A0n(egj);
        View view = egj.A0Z.A00;
        if (view != null) {
            view.setAlpha(f * 0.7f);
        }
    }
}
