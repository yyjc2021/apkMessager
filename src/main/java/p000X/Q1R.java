package p000X;

import com.facebook.graphql.enums.EnumHelper;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class Q1R {
    public static final ArrayList A00(C2JS c2js, Long l) {
        C2TI c2ti;
        C51742Ozk c51742OzkA00;
        PhC phC;
        String string;
        C066307b c066307bA09 = AbstractC066207a.A09(0, c2js.mResultSet.getCount());
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA09);
        Iterator it = c066307bA09.iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            long j = c2js.mResultSet.getLong(iA00, 18);
            String string2 = c2js.mResultSet.getString(iA00, 9);
            String str = "";
            if (string2 == null) {
                string2 = "";
            }
            int integer = c2js.mResultSet.getInteger(iA00, 110);
            int integer2 = c2js.mResultSet.getInteger(iA00, 111);
            C51741Ozj c51741OzjA00 = AbstractC57689StP.A00();
            String string3 = c2js.mResultSet.getString(iA00, 27);
            C24750yX.A0C(string3);
            c51741OzjA00.setString("id", string3);
            SXV sxv = (SXV) EnumHelper.A00(AbstractC93754aD.A0t(string2), SXV.A02);
            C24750yX.A0C(sxv);
            c51741OzjA00.A00(sxv, "folder");
            c51741OzjA00.setString(AbstractC44809L6o.A00(23), String.valueOf(j));
            c51741OzjA00.setString(AbstractC22351AkC.A00(84), String.valueOf(c2js.mResultSet.getLong(iA00, 0)));
            if (l != null && (string = l.toString()) != null) {
                str = string;
            }
            c51741OzjA00.setString("uq_seq_id", str);
            int integer3 = c2js.mResultSet.getInteger(iA00, 36);
            if (integer3 == 201) {
                c2ti = C2TI.A01;
            } else if (integer3 == 202) {
                c2ti = C2TI.A0L;
            } else if (integer3 != 204) {
                switch (integer3) {
                    case 1:
                        c2ti = C2TI.A0O;
                        break;
                    case 2:
                    case 8:
                        c2ti = C2TI.A0K;
                        break;
                    case 3:
                        c2ti = C2TI.A0R;
                        break;
                    case 4:
                        c2ti = C2TI.A0N;
                        break;
                    case 5:
                        c2ti = C2TI.A0M;
                        break;
                    case 6:
                        c2ti = C2TI.A0J;
                        break;
                    case 7:
                        c2ti = C2TI.A0U;
                        break;
                    default:
                        switch (integer3) {
                            case 13:
                                c2ti = C2TI.A0V;
                                break;
                            case 14:
                                c2ti = C2TI.A0P;
                                break;
                            case 15:
                                c2ti = C2TI.A0T;
                                break;
                            case 16:
                                c2ti = C2TI.A0S;
                                break;
                            case 17:
                                c2ti = C2TI.A07;
                                break;
                            case 18:
                                c2ti = C2TI.A08;
                                break;
                            case 19:
                                c2ti = C2TI.A09;
                                break;
                            case 20:
                                c2ti = C2TI.A06;
                                break;
                            case 21:
                                c2ti = C2TI.A0A;
                                break;
                            case 22:
                                c2ti = C2TI.A0B;
                                break;
                            case 23:
                                c2ti = C2TI.A04;
                                break;
                            case 24:
                                c2ti = C2TI.A05;
                                break;
                            default:
                                switch (integer3) {
                                    case 26:
                                        c2ti = C2TI.A0C;
                                        break;
                                    case 27:
                                        c2ti = C2TI.A02;
                                        break;
                                    case 28:
                                        c2ti = C2TI.A03;
                                        break;
                                    default:
                                        switch (integer3) {
                                            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                                c2ti = C2TI.A0F;
                                                break;
                                            case 151:
                                                c2ti = C2TI.A0G;
                                                break;
                                            case 152:
                                                c2ti = C2TI.A0D;
                                                break;
                                            case 153:
                                                c2ti = C2TI.A0E;
                                                break;
                                            case 154:
                                                c2ti = C2TI.A0H;
                                                break;
                                            case 155:
                                                c2ti = C2TI.A0I;
                                                break;
                                            default:
                                                c2ti = C2TI.A0W;
                                                break;
                                        }
                                }
                        }
                }
            } else {
                c2ti = C2TI.A0Q;
            }
            c51741OzjA00.A00(c2ti, "thread_type");
            c51741OzjA00.setString("thread_name", c2js.mResultSet.getString(iA00, 30));
            String string4 = c2js.mResultSet.getString(iA00, 33);
            if (string4 == null) {
                c51742OzkA00 = null;
            } else {
                c51742OzkA00 = AbstractC57690StQ.A00();
                c51742OzkA00.setString(TraceFieldType.Uri, string4);
            }
            c51741OzjA00.setTreeBuilder("thread_image", "thread_image", "thread_image", c51742OzkA00);
            c51741OzjA00.setBoolean("is_unread", Boolean.valueOf(c2js.mResultSet.getBoolean(iA00, 10)));
            Boolean nullableBoolean = c2js.mResultSet.getNullableBoolean(iA00, 78);
            c51741OzjA00.A00(nullableBoolean != null ? nullableBoolean.booleanValue() ? Ph7.APPROVALS : Ph7.OPEN : null, C18M.A00(71));
            Integer nullableInteger = c2js.mResultSet.getNullableInteger(iA00, 79);
            if (nullableInteger == null) {
                phC = null;
            } else {
                int iIntValue = nullableInteger.intValue();
                phC = iIntValue == -1 ? PhC.UNSET : iIntValue == 0 ? PhC.ADMIN_AND_MODERATORS_ONLY : iIntValue == 1 ? PhC.ALL_MEMBERS : PhC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            }
            c51741OzjA00.A00(phC, "join_request_approval_setting");
            c51741OzjA00.setBoolean("read_receipts_disabled", Boolean.valueOf(AnonymousClass001.A1P(integer, 1)));
            Long nullableLong = c2js.mResultSet.getNullableLong(iA00, 7);
            c51741OzjA00.setInt("mute_until_time_ms", nullableLong != null ? Integer.valueOf((int) nullableLong.longValue()) : null);
            c51741OzjA00.A00(integer2 == 1 ? PhB.DISABLED : PhB.ENABLED, "typing_indicator_setting_state");
            arrayListA1S.add(c51741OzjA00.getResult(C45843Ll8.class, 1788857129));
        }
        return arrayListA1S;
    }
}
