package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes10.dex */
public final class QLO {
    public /* bridge */ /* synthetic */ C45843Ll8 A00(byte[] bArr) {
        SXV sxv;
        PjR pjR;
        C2TI c2ti;
        String str;
        C51742Ozk c51742OzkA00;
        Ph7 ph7;
        PhC phC;
        C24750yX.A0G(bArr, 0);
        try {
            PTC ptc = (PTC) AbstractC51992PRh.A02(PTC.A0F, bArr);
            C24750yX.A0F(ptc);
            C24750yX.A0G(ptc, 0);
            C51741Ozj c51741OzjA00 = AbstractC57689StP.A00();
            c51741OzjA00.setString("id", ptc.A09);
            int i = ptc.A02;
            int iOrdinal = (i != 0 ? i != 1 ? PjN.UNRECOGNIZED : PjN.INBOX : PjN.UNKNOWN_FOLDER).ordinal();
            if (iOrdinal == 1) {
                sxv = SXV.A01;
            } else {
                if (iOrdinal != 0 && iOrdinal != 2) {
                    throw C18N.A16();
                }
                sxv = SXV.A02;
            }
            c51741OzjA00.A00(sxv, "folder");
            c51741OzjA00.setString(AbstractC44809L6o.A00(23), String.valueOf(ptc.A06));
            c51741OzjA00.setString(AbstractC22351AkC.A00(84), String.valueOf(ptc.A07));
            c51741OzjA00.setString("uq_seq_id", ptc.A0B);
            PhB phB = null;
            if (AnonymousClass001.A1N(ptc.A01 & 4)) {
                switch (ptc.A04) {
                    case 0:
                        pjR = PjR.UNKNOWN_THREAD_TYPE;
                        break;
                    case 1:
                        pjR = PjR.OPEN_ONE_TO_ONE;
                        break;
                    case 2:
                        pjR = PjR.OPEN_GROUP;
                        break;
                    case 3:
                        pjR = PjR.E2EE_OVER_WA_ONE_TO_ONE;
                        break;
                    case 4:
                        pjR = PjR.E2EE_OVER_WA_GROUP;
                        break;
                    case 5:
                        pjR = PjR.FOLDER;
                        break;
                    case 6:
                        pjR = PjR.MARKETPLACE;
                        break;
                    default:
                        pjR = PjR.UNRECOGNIZED;
                        break;
                }
                switch (pjR.ordinal()) {
                    case 1:
                        c2ti = C2TI.A0O;
                        break;
                    case 2:
                        c2ti = C2TI.A0K;
                        break;
                    case 3:
                        c2ti = C2TI.A0T;
                        break;
                    case 4:
                        c2ti = C2TI.A0S;
                        break;
                    case 5:
                        c2ti = C2TI.A0J;
                        break;
                    case 6:
                        c2ti = C2TI.A0M;
                        break;
                    default:
                        c2ti = C2TI.A0W;
                        break;
                }
            } else {
                c2ti = null;
            }
            c51741OzjA00.A00(c2ti, "thread_type");
            if ((ptc.A01 & 16) != 0) {
                str = ptc.A0A;
                if (str.length() == 0) {
                    str = null;
                }
            } else {
                str = null;
            }
            c51741OzjA00.setString("thread_name", str);
            if ((ptc.A01 & 32) == 0 || AbstractC44810L6p.A01(ptc.A0C) <= 0) {
                c51742OzkA00 = null;
            } else {
                c51742OzkA00 = AbstractC57690StQ.A00();
                c51742OzkA00.setString(TraceFieldType.Uri, ptc.A0C);
            }
            c51741OzjA00.setTreeBuilder("thread_image", "thread_image", "thread_image", c51742OzkA00);
            c51741OzjA00.setBoolean("is_unread", (ptc.A01 & 256) != 0 ? Boolean.valueOf(ptc.A0E) : null);
            c51741OzjA00.setInt("mute_until_time_ms", (ptc.A01 & 512) != 0 ? Integer.valueOf((int) ptc.A08) : null);
            c51741OzjA00.setBoolean("read_receipts_disabled", (ptc.A01 & 1024) != 0 ? Boolean.valueOf(ptc.A0D) : null);
            if ((ptc.A01 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                int i2 = ptc.A00;
                int iOrdinal2 = (i2 != 0 ? i2 != 1 ? i2 != 2 ? PjO.UNRECOGNIZED : PjO.OPEN : PjO.APPROVALS : PjO.UNKNOWN_APPROVAL_MODE).ordinal();
                if (iOrdinal2 == 1) {
                    ph7 = Ph7.APPROVALS;
                } else if (iOrdinal2 == 2) {
                    ph7 = Ph7.OPEN;
                } else {
                    if (iOrdinal2 != 0 && iOrdinal2 != 3) {
                        throw C18N.A16();
                    }
                    ph7 = Ph7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            } else {
                ph7 = null;
            }
            c51741OzjA00.A00(ph7, C18M.A00(71));
            if ((ptc.A01 & 4096) != 0) {
                int i3 = ptc.A03;
                int iOrdinal3 = (i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? PjP.UNRECOGNIZED : PjP.ALL_MEMBERS : PjP.ADMIN_AND_MODERATORS_ONLY : PjP.UNSET : PjP.UNKNOWN_JOIN_REQUEST_APPROVAL_SETTING).ordinal();
                if (iOrdinal3 == 1) {
                    phC = PhC.UNSET;
                } else if (iOrdinal3 == 2) {
                    phC = PhC.ADMIN_AND_MODERATORS_ONLY;
                } else if (iOrdinal3 == 3) {
                    phC = PhC.ALL_MEMBERS;
                } else {
                    if (iOrdinal3 != 0 && iOrdinal3 != 4) {
                        throw C18N.A16();
                    }
                    phC = PhC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            } else {
                phC = null;
            }
            c51741OzjA00.A00(phC, "join_request_approval_setting");
            if ((ptc.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                int i4 = ptc.A05;
                int iOrdinal4 = (i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? PjQ.UNRECOGNIZED : PjQ.ENABLED : PjQ.DISABLED : PjQ.DEFAULT : PjQ.UNKNOWN_TYPING_INDICATOR_SETTING).ordinal();
                if (iOrdinal4 == 1) {
                    phB = PhB.DEFAULT;
                } else if (iOrdinal4 == 2) {
                    phB = PhB.DISABLED;
                } else if (iOrdinal4 == 3) {
                    phB = PhB.ENABLED;
                } else {
                    if (iOrdinal4 != 0 && iOrdinal4 != 4) {
                        throw C18N.A16();
                    }
                    phB = PhB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            }
            c51741OzjA00.A00(phB, "typing_indicator_setting_state");
            return (C45843Ll8) c51741OzjA00.getResult(C45843Ll8.class, 1788857129);
        } catch (Pd3 unused) {
            return null;
        }
    }
}
