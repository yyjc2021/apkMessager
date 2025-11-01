package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomViewPager;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public abstract class FhG {
    public void A00() {
        EHS ehs = (EHS) this;
        switch (ehs.f1662$t) {
            case 1:
            case 3:
                ((MontageViewerFragment) ehs.A00).A0T.A03();
                break;
        }
    }

    public void A01() {
        EHS ehs = (EHS) this;
        switch (ehs.f1662$t) {
            case 1:
            case 3:
                MontageViewerFragment.A0S((MontageViewerFragment) ehs.A00);
                break;
        }
    }

    public void A02() {
        EHS ehs = (EHS) this;
        int i = ehs.f1662$t;
        Object obj = ehs.A00;
        switch (i) {
            case 0:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) obj;
                if (montageViewerFragment.A03 == 0) {
                    montageViewerFragment.A03 = C18P.A0D(montageViewerFragment.A1B);
                    break;
                }
                break;
            case 1:
            default:
                MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) obj;
                if (montageViewerFragment2.A03 == 0) {
                    montageViewerFragment2.A03 = C18P.A0D(montageViewerFragment2.A1B);
                }
                MontageViewerFragment.A0S(montageViewerFragment2);
                break;
            case 2:
                MontageViewerFragment montageViewerFragment3 = (MontageViewerFragment) obj;
                if (montageViewerFragment3.A03 == 0) {
                    montageViewerFragment3.A02 = C18P.A0D(montageViewerFragment3.A1B);
                    break;
                }
                break;
        }
    }

    public void A03() {
        EHS ehs = (EHS) this;
        if (ehs.f1662$t != 0) {
            MontageViewerFragment.A0g((MontageViewerFragment) ehs.A00, true);
        } else {
            AbstractC22352AkD.A1Q(ehs.A00);
        }
    }

    public void A04() {
        MontageBucket montageBucket;
        MontageCard montageCardA0r;
        EHS ehs = (EHS) this;
        switch (ehs.f1662$t) {
            case 1:
            case 3:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
                C30294EGz c30294EGz = montageViewerFragment.A0E;
                if (c30294EGz != null && (montageBucket = c30294EGz.A03) != null && (montageCardA0r = ECF.A0r(montageBucket)) != null && !montageCardA0r.A0Q) {
                    MontageViewerFragment.A0O(montageViewerFragment);
                    break;
                }
                break;
        }
    }

    public void A05(C62082rd c62082rd) {
        String str;
        EHS ehs = (EHS) this;
        if (2 - ehs.f1662$t != 0) {
            MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
            ECG.A1J(montageViewerFragment, C0RG.A04);
            MontageViewerFragment.A0g(montageViewerFragment, true);
            return;
        }
        MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) ehs.A00;
        ECG.A1J(montageViewerFragment2, C0RG.A04);
        MontageViewerFragment.A0g(montageViewerFragment2, true);
        if (c62082rd instanceof C25693C4o) {
            C25693C4o c25693C4o = (C25693C4o) c62082rd;
            C81433qH c81433qH = c25693C4o.A0B;
            if (c81433qH != null) {
                BS3 bs3 = c25693C4o.A0C;
                if (bs3 != null) {
                    EnumC131656Hr enumC131656Hr = bs3.A02;
                    EnumC56827SXp enumC56827SXp = bs3.A03;
                    boolean z = bs3.A0A;
                    Note note = c25693C4o.A0A;
                    str = "note";
                    if (note != null) {
                        long j = note.A05;
                        long jA0B = AbstractC22358AkJ.A0B(bs3.A07);
                        Note note2 = c25693C4o.A0A;
                        if (note2 != null) {
                            long j2 = note2.A07;
                            C2KO c2ko = C2KO.A06;
                            C2KS c2ks = C2KS.A06;
                            EnumC81693qi enumC81693qi = EnumC81693qi.A0Q;
                            BS3 bs32 = c25693C4o.A0C;
                            if (bs32 != null) {
                                c81433qH.A0E(enumC81693qi, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA0B, j2, z, bs32.A09, false);
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O("consumptionViewDataModel");
                throw C0RU.createAndThrow();
            }
            str = "notesLogger";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public void A06(C62082rd c62082rd) {
        MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ((EHS) this).A00;
        if (MontageViewerFragment.A0m(c62082rd, montageViewerFragment)) {
            MontageViewerFragment.A0a(montageViewerFragment, C0RG.A00);
        }
    }

    public void A07(C62082rd c62082rd, long j) {
        EHS ehs = (EHS) this;
        if (3 - ehs.f1662$t == 0) {
            MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
            if (MontageViewerFragment.A0m(c62082rd, montageViewerFragment)) {
                C30290EGu c30290EGu = (C30290EGu) montageViewerFragment.A1L.get();
                String strValueOf = String.valueOf(j);
                C24750yX.A0G(strValueOf, 1);
                c30290EGu.A00.put("load_duration", strValueOf);
            }
        }
    }

    public void A08(C62082rd c62082rd, String str, String str2) {
        C30294EGz c30294EGz;
        MontageBirthdayBucketPreview montageBirthdayBucketPreview;
        String str3;
        EHS ehs = (EHS) this;
        switch (ehs.f1662$t) {
            case 0:
                if (str != null) {
                    ((CustomViewPager) ((MontageViewerFragment) ehs.A00).A0O).A02 = str.equals("notVisible");
                    return;
                }
                return;
            case 1:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
                Preconditions.checkState(C18O.A1W(montageViewerFragment.A0J, EIZ.A07));
                Fragment fragmentA09 = MontageViewerFragment.A09(montageViewerFragment);
                if (!(fragmentA09 instanceof C25691C4m) || (c30294EGz = montageViewerFragment.A0E) == null || (montageBirthdayBucketPreview = c30294EGz.A02) == null || montageBirthdayBucketPreview.A00.A17 == null) {
                    return;
                }
                Context contextRequireContext = montageViewerFragment.requireContext();
                MontageViewerFragment.A0J(contextRequireContext, new C35198Gmj(fragmentA09, contextRequireContext, montageViewerFragment, str, str2, 0), montageViewerFragment);
                return;
            case 2:
                if (MontageViewerFragment.A0m(c62082rd, (MontageViewerFragment) ehs.A00) && (c62082rd instanceof C25693C4o)) {
                    C25693C4o c25693C4o = (C25693C4o) c62082rd;
                    C81433qH c81433qH = c25693C4o.A0B;
                    if (c81433qH != null) {
                        BS3 bs3 = c25693C4o.A0C;
                        if (bs3 != null) {
                            EnumC131656Hr enumC131656Hr = bs3.A02;
                            EnumC56827SXp enumC56827SXp = bs3.A03;
                            boolean z = bs3.A0A;
                            Note note = c25693C4o.A0A;
                            str3 = "note";
                            if (note != null) {
                                long j = note.A05;
                                long jA0B = AbstractC22358AkJ.A0B(bs3.A07);
                                Note note2 = c25693C4o.A0A;
                                if (note2 != null) {
                                    long j2 = note2.A07;
                                    C2KO c2ko = C2KO.A05;
                                    C2KS c2ks = C2KS.A06;
                                    EnumC81693qi enumC81693qi = EnumC81693qi.A1U;
                                    BS3 bs32 = c25693C4o.A0C;
                                    if (bs32 != null) {
                                        c81433qH.A0E(enumC81693qi, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA0B, j2, z, bs32.A09, false);
                                        return;
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("consumptionViewDataModel");
                        throw C0RU.createAndThrow();
                    }
                    str3 = "notesLogger";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return;
            default:
                MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) ehs.A00;
                MontageViewerFragment.A0f(montageViewerFragment2, str, str2);
                C30290EGu c30290EGu = (C30290EGu) montageViewerFragment2.A1L.get();
                String string = Boolean.TRUE.toString();
                C24750yX.A0G(string, 1);
                c30290EGu.A00.put("reply_montage", string);
                return;
        }
    }

    public void A09(C5QV c5qv, String str) {
        MontageBirthdayBucketPreview montageBirthdayBucketPreview;
        MontageBucket montageBucket;
        EHS ehs = (EHS) this;
        switch (ehs.f1662$t) {
            case 1:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
                C30294EGz c30294EGz = montageViewerFragment.A0E;
                if (c30294EGz != null && (montageBirthdayBucketPreview = c30294EGz.A02) != null) {
                    User user = montageBirthdayBucketPreview.A00;
                    MontageViewerFragment.A0J(montageViewerFragment.requireContext(), new C35195Gmg(user, user.A0n, ehs, str, 1), montageViewerFragment);
                    MontageViewerFragment.A0O(montageViewerFragment);
                    break;
                }
                break;
            case 3:
                MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) ehs.A00;
                C30294EGz c30294EGz2 = montageViewerFragment2.A0E;
                if (c30294EGz2 != null && (montageBucket = c30294EGz2.A03) != null) {
                    MontageCard montageCardA0r = ECF.A0r(montageBucket);
                    String str2 = montageCardA0r == null ? null : montageCardA0r.A0G;
                    UserKey userKey = montageBucket.A02;
                    if (str2 != null && userKey != null) {
                        Context contextRequireContext = montageViewerFragment2.requireContext();
                        MontageViewerFragment.A0K(contextRequireContext, new C35198Gmj(contextRequireContext, c5qv, ehs, str, str2, 1), montageViewerFragment2, userKey, montageBucket.A05);
                        break;
                    }
                }
                break;
        }
    }

    public void A0A(User user) {
        EHS ehs = (EHS) this;
        if (2 - ehs.f1662$t == 0) {
            MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
            if (C18N.A1X(C1CO.A05(ECF.A0K(montageViewerFragment)), 72341633110187361L)) {
                MontageViewerFragment.A0Y(montageViewerFragment, user.A0n);
            } else {
                ECG.A0X(montageViewerFragment).A0G(user, MontageViewerFragment.A21);
            }
        }
    }

    public void A0B(UserKey userKey) {
        EHS ehs = (EHS) this;
        switch (ehs.f1662$t) {
            case 1:
            case 2:
            case 3:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
                ECG.A1J(montageViewerFragment, C0RG.A15);
                FbUserSession fbUserSession = montageViewerFragment.A06;
                if (fbUserSession != null && ECG.A1b(userKey.f3830id, fbUserSession)) {
                    MontageViewerFragment.A0L(C6HV.A0W, montageViewerFragment, NavigationTrigger.A03("messenger_montage_viewer"));
                    break;
                } else {
                    MontageViewerFragment.A0X(montageViewerFragment, userKey);
                    break;
                }
                break;
        }
    }
}
