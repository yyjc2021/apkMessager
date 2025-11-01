package p000X;

import com.facebook.avataraudiomessagesinfo.mca.MailboxAvatarAudioMessagesInfoJNI;
import com.facebook.avataraudiomessagesv3.mca.MailboxAvatarAudioMessagesV3JNI;
import com.facebook.businessfeedback.mca.MailboxBusinessFeedbackJNI;
import com.facebook.composermenu.mca.MailboxComposerMenuJNI;
import com.facebook.copresence.mca.MailboxCopresenceJNI;
import com.facebook.familycentersupervision.mca.MailboxFamilyCenterSupervisionJNI;
import com.facebook.fxcal.mca.MailboxFXCALJNI;
import com.facebook.messengersafebrowsing.mca.MailboxMessengerSafeBrowsingJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.rtc.mca.MailboxRTCJNI;
import com.facebook.safetyinterventions.mca.MailboxSafetyInterventionsJNI;
import com.facebook.shim.mca.MailboxShimJNI;
import com.facebook.syncstates.mca.MailboxSyncStatesJNI;
import com.facebook.threadattachments.mca.MailboxThreadAttachmentsJNI;
import com.facebook.threadbusiness.mca.MailboxThreadBusinessJNI;
import com.facebook.typingindicator.mca.MailboxTypingIndicatorJNI;
import com.facebook.userprefsbool.mca.MailboxUserPrefsBoolJNI;
import com.facebook.userprefsint.mca.MailboxUserPrefsIntJNI;
import com.facebook.userprefsstring.mca.MailboxUserPrefsStringJNI;
import com.facebook.uservisibleerror.mca.MailboxUserVisibleErrorJNI;

/* renamed from: X.8rJ */
/* loaded from: classes5.dex */
public final class C187168rJ implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f475$t;
    public final Object A00;

    public C187168rJ(Object obj, int i) {
        this.f475$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        Object c9t8;
        switch (this.f475$t) {
            case 0:
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxAvatarAudioMessagesInfoJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet != null) {
                    c9t8 = new C9T8(cQLResultSet);
                }
                return new MailboxNullable(c9t8);
            case 1:
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxAvatarAudioMessagesV3JNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet2 != null) {
                    c9t8 = new C9T9(cQLResultSet2);
                }
                return new MailboxNullable(c9t8);
            case 2:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxBusinessFeedbackJNI.dispatchCqlOJO(0, ((Rz1) this.A00).A00, sqliteHolder);
                if (cQLResultSet3 != null) {
                    c9t8 = new C9TC(cQLResultSet3);
                }
                return new MailboxNullable(c9t8);
            case 3:
                return MailboxComposerMenuJNI.dispatchDasmOJO(0, ((AF0) this.A00).A00, sqliteHolder);
            case 4:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxCopresenceJNI.dispatchCqlOJO(0, ((AF0) this.A00).A00, sqliteHolder);
                if (cQLResultSet4 != null) {
                    c9t8 = new C9TE(cQLResultSet4);
                }
                return new MailboxNullable(c9t8);
            case 5:
                return MailboxCopresenceJNI.dispatchDasmOO(1, sqliteHolder);
            case 6:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxFamilyCenterSupervisionJNI.dispatchCqlOO(2, sqliteHolder);
                if (cQLResultSet5 != null) {
                    c9t8 = new C9TA(cQLResultSet5);
                }
                return new MailboxNullable(c9t8);
            case 7:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxFamilyCenterSupervisionJNI.dispatchCqlOO(3, sqliteHolder);
                if (cQLResultSet6 != null) {
                    c9t8 = new C9TB(cQLResultSet6);
                }
                return new MailboxNullable(c9t8);
            case 8:
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxFXCALJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet7 != null) {
                    c9t8 = new C2Y7(cQLResultSet7);
                }
                return new MailboxNullable(c9t8);
            case 9:
                Gx9 gx9 = (Gx9) this.A00;
                return MailboxMessengerSafeBrowsingJNI.dispatchCqlOOOOO(10, gx9.A04, gx9.A03, gx9.A02, sqliteHolder);
            case 10:
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxRTCJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet8 != null) {
                    c9t8 = new C52892Xl(cQLResultSet8);
                }
                return new MailboxNullable(c9t8);
            case 11:
                CQLResultSet cQLResultSet9 = (CQLResultSet) MailboxRTCJNI.dispatchCqlOJO(6, ((AF0) this.A00).A00, sqliteHolder);
                if (cQLResultSet9 != null) {
                    c9t8 = new C9TF(cQLResultSet9);
                }
                return new MailboxNullable(c9t8);
            case 12:
                CQLResultSet cQLResultSet10 = (CQLResultSet) MailboxSafetyInterventionsJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet10 != null) {
                    c9t8 = new C55032ct(cQLResultSet10);
                }
                return new MailboxNullable(c9t8);
            case 13:
                C94G c94g = (C94G) this.A00;
                return MailboxShimJNI.dispatchCqlOIOOO(69, c94g.A00, c94g.A02, c94g.A04, sqliteHolder);
            case 14:
                CQLResultSet cQLResultSet11 = (CQLResultSet) MailboxSyncStatesJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet11 != null) {
                    c9t8 = new C2WB(cQLResultSet11);
                }
                return new MailboxNullable(c9t8);
            case 15:
                return MailboxThreadAttachmentsJNI.dispatchDasmOIJO(0, 0, ((AF1) this.A00).A00, sqliteHolder);
            case 16:
                C59011Tgi c59011Tgi = (C59011Tgi) this.A00;
                CQLResultSet cQLResultSet12 = (CQLResultSet) MailboxThreadBusinessJNI.dispatchCqlOJJO(1, c59011Tgi.A01, c59011Tgi.A00, sqliteHolder);
                if (cQLResultSet12 != null) {
                    c9t8 = new C9TH(cQLResultSet12);
                }
                return new MailboxNullable(c9t8);
            case 17:
                CQLResultSet cQLResultSet13 = (CQLResultSet) MailboxThreadBusinessJNI.dispatchCqlOJO(5, ((AF0) this.A00).A00, sqliteHolder);
                if (cQLResultSet13 != null) {
                    c9t8 = new C9TI(cQLResultSet13);
                }
                return new MailboxNullable(c9t8);
            case 18:
                CQLResultSet cQLResultSet14 = (CQLResultSet) MailboxTypingIndicatorJNI.dispatchCqlOO(3, sqliteHolder);
                if (cQLResultSet14 != null) {
                    c9t8 = new C9TM(cQLResultSet14);
                }
                return new MailboxNullable(c9t8);
            case 19:
                CQLResultSet cQLResultSet15 = (CQLResultSet) MailboxUserPrefsBoolJNI.dispatchCqlOOO(0, null, sqliteHolder);
                if (cQLResultSet15 != null) {
                    c9t8 = new C2X0(cQLResultSet15);
                }
                return new MailboxNullable(c9t8);
            case 20:
                AF2 af2 = (AF2) this.A00;
                return MailboxUserPrefsBoolJNI.dispatchDasmOOOZ(0, af2.A02, sqliteHolder, af2.A03);
            case 21:
                CQLResultSet cQLResultSet16 = (CQLResultSet) MailboxUserPrefsIntJNI.dispatchCqlOOO(0, ((C56228Ryc) this.A00).A03, sqliteHolder);
                if (cQLResultSet16 != null) {
                    c9t8 = new C52772Ww(cQLResultSet16);
                }
                return new MailboxNullable(c9t8);
            case 22:
                return MailboxUserPrefsIntJNI.dispatchDasmOJOO(0, ((AF0) this.A00).A00, "emoji_color_pref", sqliteHolder);
            case 23:
                CQLResultSet cQLResultSet17 = (CQLResultSet) MailboxUserPrefsStringJNI.dispatchCqlOOO(0, null, sqliteHolder);
                if (cQLResultSet17 != null) {
                    c9t8 = new C2X8(cQLResultSet17);
                }
                return new MailboxNullable(c9t8);
            case 24:
                C30256EFj c30256EFj = (C30256EFj) this.A00;
                return MailboxUserPrefsStringJNI.dispatchDasmOOOO(0, c30256EFj.A02, c30256EFj.A03, sqliteHolder);
            default:
                CQLResultSet cQLResultSet18 = (CQLResultSet) MailboxUserVisibleErrorJNI.dispatchCqlOO(0, sqliteHolder);
                if (cQLResultSet18 != null) {
                    c9t8 = new C9TN(cQLResultSet18);
                }
                return new MailboxNullable(c9t8);
        }
        c9t8 = null;
        return new MailboxNullable(c9t8);
    }
}
