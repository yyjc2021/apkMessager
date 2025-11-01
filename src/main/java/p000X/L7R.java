package p000X;

import android.accounts.Account;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkerWrapper;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.bugreporter.core.model.BugReportExtraDataInternal;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.PointEditor;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.p123io.Closeables;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Skipped;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Success;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Reader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L7R implements Callable {

    /* renamed from: $t */
    public final int f2633$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public L7R(C44984LFy c44984LFy, Account[] accountArr) {
        this.f2633$t = 21;
        this.A00 = accountArr;
        this.A01 = c44984LFy;
    }

    public static ListenableFuture A00(AnonymousClass469 anonymousClass469, Object obj, Object obj2, int i) {
        return anonymousClass469.submit(new L7R(obj, obj2, i));
    }

    public static Object A01(WorkerWrapper workerWrapper, InterfaceC102504qV interfaceC102504qV, Object obj, String str) {
        interfaceC102504qV.D4t(EnumC101844pI.SUCCEEDED, str);
        C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        C101854pJ c101854pJ = ((C111405Ki) obj).A00;
        C24750yX.A0C(c101854pJ);
        C79B c79b = ((C102894rF) interfaceC102504qV).A02;
        DBUtil__DBUtil_androidKt.A02(c79b, new C79G(str, c101854pJ, 0), false, true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C79B c79b2 = ((C5KS) workerWrapper.A03).A01;
        Iterator itA10 = AbstractC22353AkE.A10(DBUtil__DBUtil_androidKt.A02(c79b2, new L7X(str, 0), true, false));
        while (itA10.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA10);
            if (interfaceC102504qV.BFL(strA0h) == EnumC101844pI.BLOCKED && AnonymousClass001.A1U(DBUtil__DBUtil_androidKt.A02(c79b2, new C44820L7b(strA0h, 3), true, false))) {
                C101804pE.A01();
                interfaceC102504qV.D4t(EnumC101844pI.ENQUEUED, strA0h);
                DBUtil__DBUtil_androidKt.A02(c79b, new C44859L8v(jCurrentTimeMillis, strA0h), false, true);
            }
        }
        return false;
    }

    public static Object A02(L7R l7r) {
        String str;
        C48215Mw4 c48215Mw4 = ((MUZ) l7r.A01).A04.A09;
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null) {
            str = "";
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("game_id", str);
        graphQlQueryParamSetA0U.A06("filter", "ONE_TIME_PAYMENT");
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45756Ljb.class, null, "InstantGamePaymentsFetchCatalogQuery", null, "fbandroid", null, 1943296841, 0, 1995705400L, 1995705400L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1obA02 = C1O9.A02((FbUserSession) l7r.A00);
        AbstractC36438HSt.A1N(c84793wtA0F);
        return c1obA02.A06(c84793wtA0F);
    }

    public static Object A03(L7R l7r) {
        String str;
        C48215Mw4 c48215Mw4 = ((MUZ) l7r.A01).A04.A09;
        if (c48215Mw4 == null || (str = c48215Mw4.A0f) == null) {
            str = "";
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("game_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45760Ljf.class, null, "InstantGamePaymentsFetchPurchasesQuery", null, "fbandroid", null, -75892315, 0, 2476229598L, 2476229598L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1obA02 = C1O9.A02((FbUserSession) l7r.A00);
        AbstractC36438HSt.A1N(c84793wtA0F);
        return c1obA02.A06(c84793wtA0F);
    }

    /* JADX WARN: Removed duplicated region for block: B:1021:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:1183:0x0a0e A[Catch: all -> 0x0b55, LOOP:12: B:1181:0x0a08->B:1183:0x0a0e, LOOP_END, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1186:0x0a28 A[Catch: all -> 0x0b55, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x0aa6 A[Catch: all -> 0x0b55, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1194:0x0abd  */
    /* JADX WARN: Removed duplicated region for block: B:1195:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:1196:0x0ac0 A[Catch: all -> 0x0b55, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1200:0x0acd A[Catch: all -> 0x0b55, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1204:0x0aee A[Catch: all -> 0x0b55, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1207:0x0afc A[Catch: all -> 0x0b55, TryCatch #10 {all -> 0x0b55, blocks: (B:890:0x005e, B:892:0x006c, B:893:0x006f, B:895:0x0075, B:896:0x0079, B:898:0x0082, B:899:0x0086, B:901:0x0090, B:902:0x0094, B:904:0x009e, B:905:0x00a2, B:911:0x00b4, B:914:0x00bf, B:917:0x00ca, B:920:0x00e5, B:923:0x00f0, B:926:0x00fb, B:928:0x00ff, B:929:0x0105, B:932:0x0121, B:933:0x0145, B:938:0x0175, B:939:0x0179, B:941:0x0181, B:943:0x0185, B:944:0x018f, B:946:0x0195, B:948:0x01d9, B:949:0x01ef, B:952:0x01fd, B:954:0x021c, B:957:0x0224, B:958:0x0239, B:959:0x028a, B:961:0x0290, B:963:0x0298, B:965:0x029e, B:966:0x02b7, B:967:0x02c3, B:969:0x02c7, B:971:0x02cd, B:972:0x02e4, B:1043:0x051d, B:1044:0x0526, B:1047:0x054c, B:1048:0x0564, B:1050:0x056a, B:1060:0x05b5, B:1068:0x0600, B:1083:0x0653, B:1085:0x0663, B:1217:0x0b54, B:1086:0x0674, B:1087:0x0678, B:1089:0x067e, B:1090:0x068a, B:1091:0x069a, B:1093:0x06a0, B:1095:0x06af, B:1096:0x06b5, B:1097:0x06b9, B:1098:0x06bd, B:1100:0x06c3, B:1102:0x06d2, B:1103:0x06d8, B:1104:0x06dc, B:1105:0x06e0, B:1107:0x06e6, B:1109:0x06f5, B:1110:0x06fb, B:1046:0x053d, B:973:0x0309, B:974:0x0359, B:976:0x035f, B:983:0x0382, B:985:0x0386, B:987:0x038a, B:989:0x0390, B:991:0x039a, B:993:0x03a4, B:995:0x03a8, B:980:0x0376, B:998:0x03b4, B:999:0x03dc, B:1000:0x03e7, B:1002:0x040c, B:1003:0x0412, B:1005:0x0418, B:1030:0x04cc, B:1026:0x04a6, B:1029:0x04ad, B:1031:0x04dd, B:1034:0x04e6, B:1035:0x04ea, B:1037:0x04f0, B:1038:0x04fc, B:1040:0x0510, B:1041:0x0515, B:1001:0x03fd, B:1111:0x06ff, B:1115:0x073e, B:1116:0x074f, B:1119:0x077d, B:1121:0x07ab, B:1123:0x07cd, B:1124:0x07e3, B:1128:0x0804, B:1129:0x0817, B:1131:0x0866, B:1132:0x0888, B:1133:0x0891, B:1135:0x08b4, B:1136:0x08bc, B:1138:0x08c2, B:1149:0x0915, B:1150:0x091a, B:1148:0x0910, B:1216:0x0b47, B:1151:0x0924, B:1152:0x0928, B:1154:0x092e, B:1155:0x093a, B:1158:0x0942, B:1161:0x0965, B:1162:0x0977, B:1164:0x097f, B:1175:0x0995, B:1176:0x0999, B:1179:0x09c0, B:1180:0x09c5, B:1181:0x0a08, B:1183:0x0a0e, B:1184:0x0a12, B:1186:0x0a28, B:1188:0x0a34, B:1189:0x0a36, B:1191:0x0aa6, B:1192:0x0aa8, B:1202:0x0ada, B:1204:0x0aee, B:1205:0x0af4, B:1207:0x0afc, B:1208:0x0b02, B:1201:0x0ad4, B:1200:0x0acd, B:1196:0x0ac0, B:1168:0x0986, B:1169:0x0989, B:1174:0x0991, B:1159:0x095d, B:1134:0x08a7, B:1120:0x078f, B:1117:0x0768, B:1212:0x0b35, B:1213:0x0b3a, B:937:0x0168, B:936:0x015a, B:925:0x00f4, B:1214:0x0b41, B:1076:0x061b, B:1079:0x0622, B:1080:0x064a, B:1006:0x0428, B:1008:0x0434, B:1010:0x043a, B:1011:0x043e, B:1013:0x0444, B:1015:0x0456, B:1017:0x045e, B:1019:0x0469, B:1022:0x0472, B:1023:0x0476, B:1141:0x08db, B:1143:0x08df, B:1144:0x08e5, B:1145:0x0907, B:1139:0x08d2), top: B:1242:0x005e, inners: #0, #3, #4, #5, #6, #7, #9, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x0b2d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(L7R l7r) {
        ViewerContext viewerContextA00;
        int i;
        ImmutableMap immutableMapBuild;
        String str;
        C4GG c4ggA0e;
        NetworkInfo activeNetworkInfo;
        String subtypeName;
        PrintWriter printWriter;
        String message;
        NMI nmi;
        String str2;
        String message2;
        BugReportExtraDataInternal bugReportExtraDataInternal;
        Boolean bool;
        String message3;
        String tag;
        String str3;
        N19 n19 = (N19) l7r.A00;
        if (n19.A00 == null) {
            NP9 np9 = (NP9) n19.A09.get();
            C48677NGu c48677NGu = (C48677NGu) l7r.A01;
            np9.A06(c48677NGu);
            n19.A00 = c48677NGu;
        }
        NP9 np92 = (NP9) n19.A09.get();
        C48677NGu c48677NGu2 = n19.A00;
        C24750yX.A0G(c48677NGu2, 0);
        c48677NGu2.A07 = System.currentTimeMillis();
        String str4 = c48677NGu2.A0t;
        String str5 = c48677NGu2.A0N;
        boolean z = c48677NGu2.A13;
        if (AbstractC29281Ij.A09(str4) || AbstractC29281Ij.A09(str5)) {
            viewerContextA00 = null;
        } else {
            Parcelable.Creator creator = ViewerContext.CREATOR;
            C1B5 c1b5 = new C1B5();
            c1b5.A05 = str4;
            c1b5.A01 = str5;
            c1b5.A0A = z;
            viewerContextA00 = c1b5.A00();
        }
        InterfaceC90234Iy interfaceC90234Iy = np92.A02;
        InterfaceC90984Mo interfaceC90984MoCjs = interfaceC90234Iy.Cjs(viewerContextA00);
        try {
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            C48207Mvw c48207MvwA00 = AbstractC47095McD.A00();
            if (np92.A00 == null) {
                np92.A06(c48677NGu2);
            }
            ImmutableMap.Builder builder = np92.A00;
            if (builder == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ImmutableMap immutableMapBuild2 = builder.build();
            try {
                String strA1A = AbstractC165607oQ.A1A(immutableMapBuild2, "Feed_UI_Count");
                c48677NGu2.A02 = strA1A != null ? Integer.parseInt(strA1A) : 0;
                String strA1A2 = AbstractC165607oQ.A1A(immutableMapBuild2, "Feed_Pool_Count");
                c48677NGu2.A01 = strA1A2 != null ? Integer.parseInt(strA1A2) : 0;
                String strA1A3 = AbstractC165607oQ.A1A(immutableMapBuild2, "Feed_DB_Count");
                c48677NGu2.A00 = strA1A3 != null ? Integer.parseInt(strA1A3) : 0;
                String strA1A4 = AbstractC165607oQ.A1A(immutableMapBuild2, "Feed_UI_Summary");
                if (strA1A4 == null) {
                    strA1A4 = "";
                }
                c48677NGu2.A0e = strA1A4;
                String strA1A5 = AbstractC165607oQ.A1A(immutableMapBuild2, "Feed_Pool_Summary");
                if (strA1A5 == null) {
                    strA1A5 = "";
                }
                c48677NGu2.A0a = strA1A5;
                String strA1A6 = AbstractC165607oQ.A1A(immutableMapBuild2, "Feed_DB_Summary");
                if (strA1A6 == null) {
                    strA1A6 = "";
                }
                c48677NGu2.A0W = strA1A6;
                c48677NGu2.A0n = AbstractC165607oQ.A1A(immutableMapBuild2, "story_card_is_from_server");
                c48677NGu2.A0o = AbstractC165607oQ.A1A(immutableMapBuild2, "story_card_photo_url");
                String strA1A7 = AbstractC165607oQ.A1A(immutableMapBuild2, "story_viewer_viewport_width");
                if (strA1A7 == null) {
                    strA1A7 = "";
                }
                c48677NGu2.A0q = strA1A7;
                String strA1A8 = AbstractC165607oQ.A1A(immutableMapBuild2, "story_viewer_viewport_height");
                c48677NGu2.A0p = strA1A8 != null ? strA1A8 : "";
            } catch (NumberFormatException e) {
                C18960nH.A0Q("BugReportWriter", e, "Number Format Exception");
            }
            WeakReference weakReference = c48207MvwA00.A0E;
            Context context = weakReference != null ? (Context) weakReference.get() : null;
            C46219Lu4 c46219Lu4 = (C46219Lu4) C273418w.A0D(np92.A0D);
            Uri uriFromFile = null;
            c46219Lu4.A07(AbstractC93744aC.A0O(c46219Lu4.A00), "AddFlyTrapExtras", null);
            if (context != null) {
                String strValueOf = String.valueOf(c48677NGu2.A06);
                NKY nky = np92.A04;
                AbstractC93744aC.A0O(nky.A00).flowMarkPoint(NKY.A00(nky, Long.parseLong(strValueOf)), "AddFlyTrapExtrasFromWorkerThread");
                i = 4;
                ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
                try {
                    builder2.putAll(np92.A06.ApC(context));
                    builder2.putAll(np92.A07.ApC(context));
                } catch (Exception e2) {
                    NHJ.A02(AbstractC10760Rg.A0Z(NP9.A0P, "getFlytrapExtrasFromWorkerThread"), "failed to get flytrap extras", e2);
                }
                immutableMapBuild = AbstractC93744aC.A0R(builder2);
            } else {
                i = 4;
                immutableMapBuild = new ImmutableMap.Builder(4).build();
            }
            c48677NGu2.A0E = immutableMapBuild;
            File file = c48207MvwA00.A08;
            if (file == null) {
                throw AnonymousClass001.A0T("Attachments directory is null, cannot proceed with runFutures.");
            }
            WeakReference weakReference2 = c48207MvwA00.A0E;
            Context context2 = weakReference2 != null ? (Context) weakReference2.get() : null;
            File file2 = c48207MvwA00.A09;
            if (file2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C24750yX.A0F(immutableMapBuild2);
            ImmutableSet immutableSet = c48207MvwA00.A05;
            ImmutableSet immutableSet2 = c48207MvwA00.A06;
            Bundle bundle = c48207MvwA00.A01;
            Boolean bool2 = true;
            boolean zEquals = bool2.equals(c48677NGu2.A0K);
            NKY nky2 = np92.A04;
            AbstractC93744aC.A0O(nky2.A00).flowMarkPoint(NKY.A00(nky2, c48677NGu2.A06), "AddAdditionalAttachment");
            C0M4 c0m4 = np92.A0F.A00;
            boolean z2 = ((C86093zc) c0m4.get()).A00().A01.lowMemory;
            if (zEquals) {
                c48677NGu2.A08 = (Uri) A00(ECH.A0p(np92.A0G), np92, file2, 10).get();
            }
            Map mapA1D = AbstractC44812L6r.A1D();
            Map mapA1D2 = AbstractC44812L6r.A1D();
            if (zEquals) {
                C24750yX.A0F(mapA1D);
                C24750yX.A0F(mapA1D2);
                C46219Lu4 c46219Lu42 = (C46219Lu4) C273418w.A0D(np92.A0D);
                c46219Lu42.A07(AbstractC93744aC.A0O(c46219Lu42.A00), "AddExtraFiles", null);
                Boolean bool3 = c48677NGu2.A0K;
                if (bool3 != null ? bool3.booleanValue() : true) {
                    ((C86093zc) c0m4.get()).A00();
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    linkedHashSetA1B.addAll(AbstractC29061Hl.A07(fbUserSessionA06, 16967));
                    linkedHashSetA1B.addAll(C273318u.A08(C18N.A0D(), 319));
                    C1F6 c1f6 = new C1F6();
                    c1f6.A07(np92.A0M);
                    c1f6.A07(np92.A0K);
                    c1f6.A07(linkedHashSetA1B);
                    c1f6.A07(immutableSet);
                    ImmutableSet immutableSetBuild = c1f6.build();
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    long jA01 = C273418w.A01(np92.A0H);
                    C4GG c4ggA0e2 = C18N.A0e(immutableSetBuild);
                    while (c4ggA0e2.hasNext()) {
                        OXZ oxz = (OXZ) c4ggA0e2.next();
                        BugReportExtraData bugReportExtraData = c48677NGu2.A0A;
                        if ("SerializedFeedStoriesBugReporter".equals(oxz.getName())) {
                            if ((bugReportExtraData != null && (bugReportExtraDataInternal = bugReportExtraData.A00) != null && (bool = bugReportExtraDataInternal.A02) != null && bool.equals(bool2)) || C18N.A1X(interfaceC90164IoA08, 36315206913107526L)) {
                                if (!c48677NGu2.A01().isEmpty() || !c48677NGu2.A02().isEmpty() || c48677NGu2.A0J != null || !C18N.A1X(interfaceC90164IoA08, 36315206913107526L)) {
                                }
                            }
                        }
                        linkedHashMapA10.put(ECH.A0p(np92.A0G).submit(new OHP(0, fbUserSessionA06, np92, oxz, c46219Lu42, interfaceC90164IoA08, file, file2)), oxz);
                    }
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    long jAxI = mobileConfigUnsafeContext.AxI(36592056216715637L);
                    try {
                        C1E6.A04(linkedHashMapA10.keySet()).A01(OHM.A00, C1E5.A01).get(jAxI, TimeUnit.SECONDS);
                    } catch (TimeoutException unused) {
                        C18960nH.A0O("BugReportWriter", "Timeout adding extra files from worker thread after %d seconds", Long.valueOf(jAxI));
                    }
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    String name = null;
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        Future future = (Future) entryA13.getKey();
                        OXZ oxz2 = (OXZ) entryA13.getValue();
                        try {
                            Map map = (Map) future.get(0L, TimeUnit.NANOSECONDS);
                            if (map != null && !map.isEmpty()) {
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                                    String strA0j = AnonymousClass001.A0j(entryA132);
                                    String strA0i = AnonymousClass001.A0i(entryA132);
                                    if (mapA1D2.containsKey(strA0j) || mapA1D.containsKey(strA0j)) {
                                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                                        linkedHashMapA102.put("provider", oxz2.getName());
                                        linkedHashMapA102.put("attachment_name", strA0j);
                                        linkedHashMapA102.put("bug_id", String.valueOf(c48677NGu2.A06));
                                        NNL.A02((NNL) C273418w.A0D(np92.A0E), "BUG_REPORT_ATTACHMENT_DUPLICATE_FILENAME", linkedHashMapA102);
                                    } else if (!mobileConfigUnsafeContext.Ac4(36310581240070815L)) {
                                        Map map2 = mapA1D;
                                        if (oxz2.shouldSendAsync()) {
                                            map2 = mapA1D2;
                                        }
                                        map2.put(strA0j, strA0i);
                                    }
                                }
                            }
                            th = null;
                        } catch (Throwable th) {
                            th = th;
                            if (th instanceof TimeoutException) {
                                message2 = "timeout";
                            } else {
                                message2 = th.getMessage();
                                if (message2 == null) {
                                    message2 = StrictModeDI.empty;
                                }
                            }
                            name = oxz2.getName();
                            C18960nH.A0O("BugReportWriter", "Failure getting or adding extra file from worker thread from provider: %s error: %s", name, message2);
                            c46219Lu42.A0A(name, message2);
                            NHJ.A02(AbstractC10760Rg.A0k(NP9.A0P, "addExtraFileFromWorkerThread.", name), "Failed to serialize bug report extra file attachment from provider", th);
                        }
                        np92.A05.A0C(oxz2.getName(), "data", th, jA01);
                    }
                    Iterator itA0t = C18O.A0t(linkedHashMapA10);
                    while (itA0t.hasNext()) {
                        ((Future) itA0t.next()).cancel(true);
                    }
                    PointEditor pointEditorMarkPointWithEditor = AbstractC93744aC.A0O(nky2.A00).markPointWithEditor(NKY.A00(nky2, c48677NGu2.A06), "AddExtraFileFromWorkerThread");
                    if (name != null) {
                        pointEditorMarkPointWithEditor.addPointData("provider_exception", name);
                    }
                    pointEditorMarkPointWithEditor.markerEditingCompleted();
                } else {
                    C46219Lu4 c46219Lu43 = (C46219Lu4) C273418w.A0D(np92.A0D);
                    c46219Lu43.A07(AbstractC93744aC.A0O(c46219Lu43.A00), "SkipExtraFiles", null);
                }
                boolean z3 = ((C86093zc) c0m4.get()).A00().A01.lowMemory;
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                long jA012 = C273418w.A01(np92.A0H);
                LinkedHashMap linkedHashMapA103 = C18N.A10();
                ArrayList arrayListA0u = AnonymousClass001.A0u(0);
                LinkedHashSet<InterfaceC876346d> linkedHashSetA1B2 = AbstractC165607oQ.A1B();
                linkedHashSetA1B2.addAll(np92.A0N);
                linkedHashSetA1B2.addAll(np92.A0L);
                linkedHashSetA1B2.addAll(immutableSet2);
                linkedHashSetA1B2.addAll(arrayListA0u);
                linkedHashSetA1B2.addAll(AbstractC29061Hl.A07(fbUserSessionA06, 338));
                Set setA0A = AbstractC272018e.A0A(309);
                C24750yX.A0C(setA0A);
                linkedHashSetA1B2.addAll(setA0A);
                for (InterfaceC876346d interfaceC876346d : linkedHashSetA1B2) {
                    if (z3 && interfaceC876346d.isMemoryIntensive()) {
                        NMI nmi2 = np92.A05;
                        tag = interfaceC876346d.getTag();
                        str3 = "low_memory_skip";
                        nmi2.A0C(tag, "low_memory_skip", ECF.A1I("skipping because device low on memory"), 0L);
                    } else if (c48677NGu2.A14 && interfaceC876346d.isUserIdentifiable()) {
                        NMI nmi3 = np92.A05;
                        tag = interfaceC876346d.getTag();
                        str3 = "user_identifiable_skip";
                        nmi3.A0C(tag, "user_identifiable_skip", null, 0L);
                    } else {
                        linkedHashMapA103.put(ECH.A0p(np92.A0G).submit(new OHH(0, interfaceC876346d, np92, interfaceC90164IoA082, file2, file, fbUserSessionA06)), interfaceC876346d);
                    }
                    ((C46219Lu4) C273418w.A0D(np92.A0D)).A0A(tag, str3);
                }
                long jA0B = C18N.A0B(interfaceC90164IoA082, 36592056216715637L);
                try {
                    C1E6.A04(linkedHashMapA103.keySet()).A01(OHL.A00, C1E5.A01).get(jA0B, TimeUnit.SECONDS);
                } catch (TimeoutException e3) {
                    C18960nH.A0O("BugReportWriter", "Timeout adding extra files from BugReportExtraFileProviders after %d seconds", Long.valueOf(jA0B), e3);
                }
                LinkedHashMap linkedHashMapA104 = C18N.A10();
                LinkedHashMap linkedHashMapA105 = C18N.A10();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator itA102 = AnonymousClass001.A10(linkedHashMapA103);
                while (itA102.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(itA102);
                    Future future2 = (Future) entryA133.getKey();
                    InterfaceC876346d interfaceC876346d2 = (InterfaceC876346d) entryA133.getValue();
                    try {
                        try {
                            MMU mmu = (MMU) future2.get(0L, TimeUnit.NANOSECONDS);
                            if (mmu instanceof LVN) {
                                LVN lvn = (LVN) mmu;
                                LinkedHashMap linkedHashMap = linkedHashMapA104;
                                if (lvn.A03) {
                                    linkedHashMap = linkedHashMapA105;
                                }
                                String str6 = lvn.A00;
                                String str7 = lvn.A01;
                                linkedHashMap.put(str6, str7);
                                C47R[] c47rArr = BugReportAttachment.A05;
                                Uri uri = Uri.parse(str7);
                                C24750yX.A0C(uri);
                                BugReportAttachment bugReportAttachmentA00 = BugReportAttachment.Companion.A00(uri, BugReportAttachmentMediaSource.A08, BugReportAttachmentMediaType.A03, lvn.A02);
                                if (bugReportAttachmentA00 != null) {
                                    BugReportAttachmentResult$Success bugReportAttachmentResult$Success = new BugReportAttachmentResult$Success();
                                    bugReportAttachmentResult$Success.A00 = bugReportAttachmentA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t3.add(bugReportAttachmentResult$Success);
                                }
                            } else if (mmu instanceof LVM) {
                                C47R[] c47rArr2 = BugReportAttachmentResult$Skipped.A05;
                                LVM lvm = (LVM) mmu;
                                arrayListA0t.add(new BugReportAttachmentResult$Skipped(BugReportAttachmentMediaSource.A08, BugReportAttachmentMediaType.A03, lvm.A00, lvm.A01, lvm.A02));
                            } else if (mmu instanceof LVL) {
                                C47R[] c47rArr3 = BugReportAttachmentResult$Failed.A05;
                                LVL lvl = (LVL) mmu;
                                arrayListA0t2.add(new BugReportAttachmentResult$Failed(BugReportAttachmentMediaSource.A08, BugReportAttachmentMediaType.A03, lvl.A01, lvl.A02, lvl.A00));
                            } else {
                                try {
                                    throw C18N.A16();
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        if (th instanceof TimeoutException) {
                                            message3 = "timeout";
                                        } else {
                                            message3 = th.getMessage();
                                            if (message3 == null) {
                                                message3 = StrictModeDI.empty;
                                            }
                                        }
                                        String tag2 = interfaceC876346d2.getTag();
                                        C18960nH.A0O("BugReportWriter", "Failure getting or adding extra file from BugReportExtraFileProvider: %s error: %s", tag2, message3);
                                        ((C46219Lu4) C273418w.A0D(np92.A0D)).A0A(tag2, message3);
                                        NHJ.A02(AbstractC10760Rg.A0k(NP9.A0P, "addExtraFileFromBugReportExtraFileProviders.", tag2), "Failed to process BugReportExtraFileProvider", th);
                                        np92.A05.A0C(tag2, "attachment", th, jA012);
                                    } catch (Throwable th3) {
                                        np92.A05.A0C(interfaceC876346d2.getTag(), "attachment", th, jA012);
                                        throw th3;
                                    }
                                }
                            }
                            np92.A05.A0C(interfaceC876346d2.getTag(), "attachment", null, jA012);
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                Iterator itA0t2 = C18O.A0t(linkedHashMapA103);
                while (itA0t2.hasNext()) {
                    ((Future) itA0t2.next()).cancel(true);
                }
                mapA1D.putAll(linkedHashMapA104);
                mapA1D2.putAll(linkedHashMapA105);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    BugReportAttachmentResult$Skipped bugReportAttachmentResult$Skipped = (BugReportAttachmentResult$Skipped) it.next();
                    C24750yX.A0G(bugReportAttachmentResult$Skipped, 0);
                    List listA0t = c48677NGu2.A0x;
                    if (listA0t == null) {
                        listA0t = AnonymousClass001.A0t();
                        c48677NGu2.A0x = listA0t;
                    }
                    listA0t.add(bugReportAttachmentResult$Skipped);
                }
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    BugReportAttachmentResult$Failed bugReportAttachmentResult$Failed = (BugReportAttachmentResult$Failed) it2.next();
                    C24750yX.A0G(bugReportAttachmentResult$Failed, 0);
                    List listA0t2 = c48677NGu2.A0v;
                    if (listA0t2 == null) {
                        listA0t2 = AnonymousClass001.A0t();
                        c48677NGu2.A0v = listA0t2;
                    }
                    listA0t2.add(bugReportAttachmentResult$Failed);
                }
                Iterator it3 = arrayListA0t3.iterator();
                while (it3.hasNext()) {
                    BugReportAttachmentResult$Success bugReportAttachmentResult$Success2 = (BugReportAttachmentResult$Success) it3.next();
                    C24750yX.A0G(bugReportAttachmentResult$Success2, 0);
                    List listA0t3 = c48677NGu2.A0y;
                    if (listA0t3 == null) {
                        listA0t3 = AnonymousClass001.A0t();
                        c48677NGu2.A0y = listA0t3;
                    }
                    listA0t3.add(bugReportAttachmentResult$Success2);
                }
            }
            LinkedHashMap linkedHashMapA106 = C18N.A10();
            long jA013 = C273418w.A01(np92.A0H);
            C22476AmG c22476AmG = new C22476AmG(7, np92, linkedHashMapA106);
            c22476AmG.invoke("screenshots", new L7R(c48677NGu2, mapA1D2, 7));
            c22476AmG.invoke("screencast", new L7R(c48677NGu2, mapA1D2, 8));
            c22476AmG.invoke("videos", new L7R(c48677NGu2, mapA1D2, 9));
            InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
            if (zEquals) {
                if (z2) {
                    np92.A05.A0C("mobileconfigs.txt", "low_memory_skip", ECF.A1I("skipping because device low on memory"), 0L);
                } else {
                    c22476AmG.invoke(AnonymousClass000.A00(312), new OHB(1, file, np92, mapA1D2));
                }
                c22476AmG.invoke("mobileconfig_additional_info", new OHE(2, mapA1D2, file, np92, fbUserSessionA06));
                if (z2) {
                    np92.A05.A0C("debuglog-latest.txt", "low_memory_skip", ECF.A1I("skipping because device low on memory"), 0L);
                } else {
                    c22476AmG.invoke("debug_logs", new OHP(fbUserSessionA06, np92, interfaceC90164IoA083, file, file2, mapA1D2, mapA1D, i));
                }
                c22476AmG.invoke("stack_trace_dump", new OHP(fbUserSessionA06, np92, interfaceC90164IoA083, file, file2, mapA1D2, mapA1D, 1));
                C0X0 c0x0A00 = AbstractC47094McC.A00(context2);
                if (c0x0A00 != null) {
                    c22476AmG.invoke("sysdump", new OHH(1, interfaceC90164IoA083, np92, c0x0A00, mapA1D, mapA1D2, fbUserSessionA06));
                }
                c22476AmG.invoke("debug_info", new OHP(2, mapA1D, np92, interfaceC90164IoA083, file, immutableMapBuild2, mapA1D2, file2));
                if (bundle != null) {
                    c22476AmG.invoke("view_hierarchy", new OHH(2, bundle, np92, interfaceC90164IoA083, file, mapA1D2, mapA1D));
                }
                c22476AmG.invoke(AnonymousClass000.A00(236), new OHH(3, interfaceC90164IoA083, np92, mapA1D, file, mapA1D2, file2));
                c22476AmG.invoke("attribution_id_debug", new OHP(fbUserSessionA06, np92, interfaceC90164IoA083, file, file2, mapA1D2, mapA1D, 3));
                c22476AmG.invoke("plog_attachments", new OHB(0, file, c48677NGu2, mapA1D2));
                if (C18N.A1X(interfaceC90164IoA083, 36310581236269713L)) {
                    File fileA0F = AnonymousClass001.A0F(file, "network_diagnostics.txt");
                    C24750yX.A0F(mapA1D2);
                    AbstractC93734aB.A1S(fileA0F.toURI(), "network_diagnostics.txt", mapA1D2);
                    ECH.A0p(np92.A0G).execute(new RunnableC50049OAn(np92, file));
                }
            } else {
                zEquals = false;
            }
            long jA0B2 = C18N.A0B(interfaceC90164IoA083, 36592056216650100L);
            try {
                C1E6.A04(linkedHashMapA106.keySet()).A01(OHN.A00, C1E5.A01).get(jA0B2, TimeUnit.SECONDS);
            } catch (TimeoutException unused2) {
                C18960nH.A0O("BugReportWriter", "Timeout getting attachment extra data after %d seconds", Long.valueOf(jA0B2));
            }
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            Iterator itA103 = AnonymousClass001.A10(linkedHashMapA106);
            while (itA103.hasNext()) {
                Map.Entry entryA134 = AnonymousClass001.A13(itA103);
                Future future3 = (Future) entryA134.getKey();
                String str8 = (String) entryA134.getValue();
                try {
                    future3.get(0L, TimeUnit.NANOSECONDS);
                    nmi = np92.A05;
                    str2 = "attachment";
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                    try {
                        if (th instanceof TimeoutException) {
                            arrayListA0t4.add(str8);
                            message = "timeout";
                        } else {
                            message = th.getMessage();
                            if (message == null) {
                                message = StrictModeDI.empty;
                            }
                        }
                        C18960nH.A0O("BugReportWriter", "Failure getting or adding attachment extra data from future: %s error: %s", str8, message);
                        ((C46219Lu4) C273418w.A0D(np92.A0D)).A0A(str8, message);
                        NHJ.A02(AbstractC10760Rg.A0k(NP9.A0P, "bugReportAttachmentFuture.", str8), "Bug report attachment future failed", th);
                        nmi = np92.A05;
                        str2 = "attachment";
                    } catch (Throwable th7) {
                        np92.A05.A0C(str8, "attachment", th, jA013);
                        throw th7;
                    }
                }
                nmi.A0C(str8, str2, th, jA013);
            }
            Iterator itA0t3 = C18O.A0t(linkedHashMapA106);
            while (itA0t3.hasNext()) {
                ((Future) itA0t3.next()).cancel(true);
            }
            String strJoin = arrayListA0t4.isEmpty() ? "none" : TextUtils.join(", ", arrayListA0t4);
            C24750yX.A0F(mapA1D);
            LinkedHashMap linkedHashMapA04 = C05A.A04(mapA1D);
            C24750yX.A0F(mapA1D2);
            LinkedHashMap linkedHashMapA042 = C05A.A04(mapA1D2);
            File fileA0F2 = AnonymousClass001.A0F(file2, "attachment_metadata.txt");
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("sync", NP9.A02(linkedHashMapA04));
                jSONObjectA15.put("async", NP9.A02(linkedHashMapA042));
            } catch (JSONException e4) {
                e = e4;
                str = "Failed to create attachment metadata json";
            }
            try {
                printWriter = new PrintWriter(fileA0F2);
            } catch (FileNotFoundException e5) {
                e = e5;
                str = "Attachment metadata file not found";
                C18960nH.A0H("BugReportWriter", str, e);
                c48677NGu2.A05(C05A.A0D(AbstractC22356AkH.A1b("attachments_size_async", String.valueOf(NP9.A00(linkedHashMapA042)), C18N.A17("attachments_size_sync", String.valueOf(NP9.A00(linkedHashMapA04))))));
                if (zEquals) {
                    AbstractC93734aB.A1S(uriFromFile, "attachment_metadata.txt", linkedHashMapA04);
                }
                Uri uriFromFile2 = Uri.fromFile(file2);
                C24750yX.A0C(uriFromFile2);
                c48677NGu2.A09 = uriFromFile2;
                c48677NGu2.A0s = strJoin;
                ImmutableMap.Builder builder3 = new ImmutableMap.Builder(i);
                builder3.putAll(linkedHashMapA04);
                c48677NGu2.A0D = builder3.build();
                ImmutableMap.Builder builder4 = new ImmutableMap.Builder(i);
                builder4.putAll(linkedHashMapA042);
                c48677NGu2.A0C = builder4.build();
                c48677NGu2.A0V = Calendar.getInstance().getTime().toString();
                ImmutableSet immutableSet3 = c48207MvwA00.A04;
                LinkedHashMap linkedHashMapA107 = C18N.A10();
                c4ggA0e = C18N.A0e(immutableSet3);
                while (c4ggA0e.hasNext()) {
                }
                c48677NGu2.A05(linkedHashMapA107);
                activeNetworkInfo = ((ConnectivityManager) AbstractC93744aC.A0c(np92.A01, 1, 131195)).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                }
                c48677NGu2.A0f = subtypeName;
                JSONObject jSONObject = new JSONObject(C05A.A0D(AbstractC22356AkH.A1b("tap_send_time", String.valueOf(c48677NGu2.A07 / 1000), C18N.A17("flow_start_time", String.valueOf(c48677NGu2.A04 / 1000)))));
                Map mapA0D = C05A.A0D(C18N.A17("bug_reporting_times", jSONObject.toString()), C18N.A17("system_uptime", String.valueOf(SystemClock.elapsedRealtime())), C18N.A17("process_uptime", String.valueOf(Process.getElapsedCpuTime())));
                c48677NGu2.A05(C18O.A0x("bug_reporting_times", jSONObject.toString()));
                c48677NGu2.A05(mapA0D);
                C466523m c466523m = (C466523m) C272118f.A01(131189);
                C24B c24b = c466523m.A01;
                if (c24b != null) {
                }
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C28051Cd c28051Cd = AbstractC99374ka.A09;
                C24750yX.A0D(c28051Cd);
                int iOrdinal = fbSharedPreferencesA0W.AcA(c28051Cd).ordinal();
                c48677NGu2.A05(C18O.A0x("rageshake_status", new JSONObject(C05A.A0D(AbstractC44812L6r.A1a("shake_manager_state", c24d != null ? Boolean.valueOf(c24d.A03) : null, C18N.A17("pref_key_value", iOrdinal != 1 ? iOrdinal != 0 ? "default" : C18M.A00(1952) : C18M.A00(1951)), C18N.A17("detector_state", String.valueOf(c466523m.A04)), C18N.A17("sensor_registration_state", c24b != null ? Boolean.valueOf(c24b.A01) : null)))).toString()));
                c48677NGu2.A0V = Calendar.getInstance().getTime().toString();
                interfaceC90984MoCjs.close();
                n19.A00 = null;
                return c48677NGu2;
            }
            try {
                ECJ.A1E(printWriter, jSONObjectA15);
                printWriter.close();
                uriFromFile = Uri.fromFile(fileA0F2);
                c48677NGu2.A05(C05A.A0D(AbstractC22356AkH.A1b("attachments_size_async", String.valueOf(NP9.A00(linkedHashMapA042)), C18N.A17("attachments_size_sync", String.valueOf(NP9.A00(linkedHashMapA04))))));
                if (zEquals && uriFromFile != null) {
                    AbstractC93734aB.A1S(uriFromFile, "attachment_metadata.txt", linkedHashMapA04);
                }
                Uri uriFromFile22 = Uri.fromFile(file2);
                C24750yX.A0C(uriFromFile22);
                c48677NGu2.A09 = uriFromFile22;
                c48677NGu2.A0s = strJoin;
                ImmutableMap.Builder builder32 = new ImmutableMap.Builder(i);
                builder32.putAll(linkedHashMapA04);
                c48677NGu2.A0D = builder32.build();
                ImmutableMap.Builder builder42 = new ImmutableMap.Builder(i);
                builder42.putAll(linkedHashMapA042);
                c48677NGu2.A0C = builder42.build();
                c48677NGu2.A0V = Calendar.getInstance().getTime().toString();
                ImmutableSet immutableSet32 = c48207MvwA00.A04;
                LinkedHashMap linkedHashMapA1072 = C18N.A10();
                c4ggA0e = C18N.A0e(immutableSet32);
                while (c4ggA0e.hasNext()) {
                    c4ggA0e.next();
                }
                c48677NGu2.A05(linkedHashMapA1072);
                activeNetworkInfo = ((ConnectivityManager) AbstractC93744aC.A0c(np92.A01, 1, 131195)).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    c48677NGu2.A0g = activeNetworkInfo.getTypeName();
                    subtypeName = activeNetworkInfo.getSubtypeName();
                    if (subtypeName != null) {
                    }
                    JSONObject jSONObject2 = new JSONObject(C05A.A0D(AbstractC22356AkH.A1b("tap_send_time", String.valueOf(c48677NGu2.A07 / 1000), C18N.A17("flow_start_time", String.valueOf(c48677NGu2.A04 / 1000)))));
                    Map mapA0D2 = C05A.A0D(C18N.A17("bug_reporting_times", jSONObject2.toString()), C18N.A17("system_uptime", String.valueOf(SystemClock.elapsedRealtime())), C18N.A17("process_uptime", String.valueOf(Process.getElapsedCpuTime())));
                    c48677NGu2.A05(C18O.A0x("bug_reporting_times", jSONObject2.toString()));
                    c48677NGu2.A05(mapA0D2);
                    C466523m c466523m2 = (C466523m) C272118f.A01(131189);
                    C24B c24b2 = c466523m2.A01;
                    C24D c24d = c24b2 != null ? c24b2.A02 : null;
                    FbSharedPreferences fbSharedPreferencesA0W2 = C18P.A0W();
                    C28051Cd c28051Cd2 = AbstractC99374ka.A09;
                    C24750yX.A0D(c28051Cd2);
                    int iOrdinal2 = fbSharedPreferencesA0W2.AcA(c28051Cd2).ordinal();
                    c48677NGu2.A05(C18O.A0x("rageshake_status", new JSONObject(C05A.A0D(AbstractC44812L6r.A1a("shake_manager_state", c24d != null ? Boolean.valueOf(c24d.A03) : null, C18N.A17("pref_key_value", iOrdinal2 != 1 ? iOrdinal2 != 0 ? "default" : C18M.A00(1952) : C18M.A00(1951)), C18N.A17("detector_state", String.valueOf(c466523m2.A04)), C18N.A17("sensor_registration_state", c24b2 != null ? Boolean.valueOf(c24b2.A01) : null)))).toString()));
                    c48677NGu2.A0V = Calendar.getInstance().getTime().toString();
                    interfaceC90984MoCjs.close();
                    n19.A00 = null;
                    return c48677NGu2;
                }
                subtypeName = "NONE";
                c48677NGu2.A0g = "NONE";
                c48677NGu2.A0f = subtypeName;
                JSONObject jSONObject22 = new JSONObject(C05A.A0D(AbstractC22356AkH.A1b("tap_send_time", String.valueOf(c48677NGu2.A07 / 1000), C18N.A17("flow_start_time", String.valueOf(c48677NGu2.A04 / 1000)))));
                Map mapA0D22 = C05A.A0D(C18N.A17("bug_reporting_times", jSONObject22.toString()), C18N.A17("system_uptime", String.valueOf(SystemClock.elapsedRealtime())), C18N.A17("process_uptime", String.valueOf(Process.getElapsedCpuTime())));
                c48677NGu2.A05(C18O.A0x("bug_reporting_times", jSONObject22.toString()));
                c48677NGu2.A05(mapA0D22);
                C466523m c466523m22 = (C466523m) C272118f.A01(131189);
                C24B c24b22 = c466523m22.A01;
                if (c24b22 != null) {
                }
                FbSharedPreferences fbSharedPreferencesA0W22 = C18P.A0W();
                C28051Cd c28051Cd22 = AbstractC99374ka.A09;
                C24750yX.A0D(c28051Cd22);
                int iOrdinal22 = fbSharedPreferencesA0W22.AcA(c28051Cd22).ordinal();
                c48677NGu2.A05(C18O.A0x("rageshake_status", new JSONObject(C05A.A0D(AbstractC44812L6r.A1a("shake_manager_state", c24d != null ? Boolean.valueOf(c24d.A03) : null, C18N.A17("pref_key_value", iOrdinal22 != 1 ? iOrdinal22 != 0 ? "default" : C18M.A00(1952) : C18M.A00(1951)), C18N.A17("detector_state", String.valueOf(c466523m22.A04)), C18N.A17("sensor_registration_state", c24b22 != null ? Boolean.valueOf(c24b22.A01) : null)))).toString()));
                c48677NGu2.A0V = Calendar.getInstance().getTime().toString();
                interfaceC90984MoCjs.close();
                n19.A00 = null;
                return c48677NGu2;
            } catch (Throwable th8) {
                try {
                    throw th8;
                } catch (Throwable th9) {
                    C0GM.A00(printWriter, th8);
                    throw th9;
                }
            }
        } catch (Throwable th10) {
            try {
                throw th10;
            } catch (Throwable th11) {
                C0GM.A00(interfaceC90984MoCjs, th10);
                throw th11;
            }
        }
    }

    public static Object A05(L7R l7r) {
        try {
            File fileA0F = AnonymousClass001.A0F((File) l7r.A00, "report.txt");
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(AbstractC44810L6p.A0b(fileA0F));
            try {
                C21590ru c21590ruA00 = C19520oC.A00();
                if (c21590ruA00 == null) {
                    throw AnonymousClass001.A0P("GlobalErrorReporter.getInstance() is null");
                }
                RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Report requested by developer");
                C21070r1 c21070r1 = c21590ruA00.A00;
                String str = (String) c21070r1.A0g.get();
                String str2 = (String) c21070r1.A0J.get();
                String str3 = (String) c21070r1.A0I.get();
                String str4 = (String) c21070r1.A0e.get();
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                mapA0w2.putAll(mapA0w);
                C20500pw.A03(str, str2, str3, str4, mapA0w2);
                C20500pw.A02(AbstractC19630oQ.A4k, "j", mapA0w2);
                C20500pw.A02(AbstractC19630oQ.A6n, C0EL.A01(runtimeExceptionA0T), mapA0w2);
                C20500pw.A05(mapA0w2);
                Properties properties = new Properties();
                properties.putAll(mapA0w2);
                properties.store(bufferedOutputStream, "");
                bufferedOutputStream.flush();
                Uri uriFromFile = Uri.fromFile(fileA0F);
                C24750yX.A0C(uriFromFile);
                return uriFromFile;
            } finally {
                Closeables.A00(bufferedOutputStream, false);
            }
        } catch (Exception e) {
            NHJ.A02(AbstractC10760Rg.A0Z(NP9.A0P, "generateAcraReport"), "failed to generate ACRA report", e);
            return null;
        }
    }

    public static Object A06(L7R l7r) {
        C863740i c863740iA0T = AbstractC44812L6r.A0T();
        NjF njF = (NjF) l7r.A00;
        String str = NjF.__redex_internal_original_name;
        C0M4 c0m4 = njF.A01;
        AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "AccountLoginQueries_start");
        C43M c43m = njF.A00;
        CallerContext callerContextA06 = CallerContext.A06(NjF.class);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = njF.A07.iterator();
        while (it.hasNext()) {
            C49525Npy.A00(arrayListA0t, it);
        }
        c43m.A00(callerContextA06, c863740iA0T, arrayListA0t, "handleLogin");
        AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(c0m4), "AccountLoginQueries_end");
        ((C2OL) njF.A02.get()).A00();
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:678:0x0473
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static java.lang.Object A07(p000X.L7R r40, int r41) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.L7R.A07(X.L7R, int):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:624:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x046a  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        C54912ca c54912caA00;
        boolean z;
        File fileBAj;
        Class<C1I5> cls;
        Object[] objArr;
        String str;
        boolean zA01;
        int i;
        C101824pG c101824pG;
        int i2 = this.f2633$t;
        switch (i2) {
            case 0:
                return BitmapFactory.decodeFile(((C122105p0) this.A01).A01);
            case 1:
                C9a3 c9a3 = (C9a3) this.A00;
                WorkerWrapper workerWrapper = (WorkerWrapper) this.A01;
                if (c9a3 instanceof C111415Kj) {
                    MWH c45051LMe = ((C111415Kj) c9a3).A00;
                    InterfaceC102504qV interfaceC102504qV = workerWrapper.A05;
                    String str2 = workerWrapper.A07;
                    EnumC101844pI enumC101844pIBFL = interfaceC102504qV.BFL(str2);
                    DBUtil__DBUtil_androidKt.A02(((C103184s5) workerWrapper.A02.A0L()).A01, new L7X(str2, 4), false, true);
                    zA01 = false;
                    if (enumC101844pIBFL != null) {
                        if (enumC101844pIBFL == EnumC101844pI.RUNNING) {
                            if (c45051LMe instanceof C111405Ki) {
                                C101804pE.A01();
                                c101824pG = workerWrapper.A04;
                                if (!(c101824pG.A06 != 0)) {
                                    return A01(workerWrapper, interfaceC102504qV, c45051LMe, str2);
                                }
                            } else {
                                boolean z2 = c45051LMe instanceof C45050LMd;
                                C101804pE.A01();
                                if (z2) {
                                    i = -256;
                                    zA01 = WorkerWrapper.A01(workerWrapper, i);
                                } else {
                                    c101824pG = workerWrapper.A04;
                                    if (!AnonymousClass001.A1N((c101824pG.A06 > 0L ? 1 : (c101824pG.A06 == 0L ? 0 : -1)))) {
                                        if (c45051LMe == null) {
                                            c45051LMe = new C45051LMe();
                                        }
                                        zA01 = workerWrapper.A02(c45051LMe);
                                    }
                                }
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C79B c79b = ((C102894rF) interfaceC102504qV).A02;
                            DBUtil__DBUtil_androidKt.A02(c79b, new C44859L8v(jCurrentTimeMillis, str2), false, true);
                            interfaceC102504qV.D4t(EnumC101844pI.ENQUEUED, str2);
                            DBUtil__DBUtil_androidKt.A02(c79b, new C44820L7b(str2, 5), false, true);
                            DBUtil__DBUtil_androidKt.A02(c79b, new L7d(c101824pG.A00, str2, 2), false, true);
                            DBUtil__DBUtil_androidKt.A02(c79b, new C44820L7b(str2, 6), false, true);
                            interfaceC102504qV.BiW(str2, -1L);
                            zA01 = false;
                        } else if (!enumC101844pIBFL.A00()) {
                            i = -512;
                            zA01 = WorkerWrapper.A01(workerWrapper, i);
                        }
                    }
                } else {
                    if (c9a3 instanceof C45053LMq) {
                        workerWrapper.A02(((C45053LMq) c9a3).A00);
                    } else {
                        if (!(c9a3 instanceof C187798sa)) {
                            throw C18N.A16();
                        }
                        int i3 = ((C187798sa) c9a3).A00;
                        InterfaceC102504qV interfaceC102504qV2 = workerWrapper.A05;
                        String str3 = workerWrapper.A07;
                        EnumC101844pI enumC101844pIBFL2 = interfaceC102504qV2.BFL(str3);
                        if (enumC101844pIBFL2 == null || enumC101844pIBFL2.A00()) {
                            C101804pE.A01();
                        } else {
                            C101804pE.A01();
                            interfaceC102504qV2.D4t(EnumC101844pI.ENQUEUED, str3);
                            interfaceC102504qV2.D4v(str3, i3);
                            interfaceC102504qV2.BiW(str3, -1L);
                            zA01 = true;
                        }
                    }
                    zA01 = false;
                }
                return Boolean.valueOf(zA01);
            case 2:
                if (AbstractC40851qU.A01.Bc3()) {
                    AbstractC40851qU.A01("loadBundleConfig");
                }
                try {
                    Reader inputStreamReader = new InputStreamReader((InputStream) this.A00, AnonymousClass062.A05);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                    try {
                        String strA00 = AnonymousClass063.A00(bufferedReader);
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        JSONArray jSONArray = new JSONObject(strA00).getJSONArray("assembled_bundles");
                        int length = jSONArray.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            JSONArray jSONArray2 = jSONArray.getJSONObject(i4).getJSONArray("localized_information");
                            int length2 = jSONArray2.length();
                            for (int i5 = 0; i5 < length2; i5++) {
                                JSONObject jSONObject = jSONArray2.getJSONObject(i5);
                                JSONArray jSONArray3 = jSONObject.getJSONObject("meta").getJSONArray("included_bloks_apps_ids");
                                jSONArray3.length();
                                String string = jSONArray3.getJSONObject(0).getString("app_id");
                                String string2 = jSONObject.getString("bundle_type");
                                C24750yX.A0C(string2);
                                for (Integer num : C0RG.A00(2)) {
                                    if ((1 - num.intValue() != 0 ? "prepackaged" : "prebundled").equals(string2)) {
                                        if (num.intValue() == 0) {
                                            String string3 = jSONObject.getString("locale");
                                            String string4 = jSONObject.getJSONObject("public_cdn_url").getString("value");
                                            String string5 = jSONObject.getString("content_security_type");
                                            C24750yX.A0C(string5);
                                            for (Integer num2 : C0RG.A00(2)) {
                                                if ((1 - num2.intValue() != 0 ? "normal" : "secure").equals(string5)) {
                                                    String string6 = jSONArray3.getJSONObject(0).getString("checksum");
                                                    if (string6 != null && string4 != null) {
                                                        LBY lby = new LBY(string6, num2, string4);
                                                        if (string != null && string3 != null) {
                                                            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:%s", string, string3);
                                                            C24750yX.A0C(strLocaleSafe);
                                                            linkedHashMap.put(strLocaleSafe, lby);
                                                        }
                                                    }
                                                    C24750yX.A08();
                                                    throw C0RU.createAndThrow();
                                                }
                                            }
                                            throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                                        }
                                    }
                                }
                                throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                            }
                        }
                        return linkedHashMap;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(bufferedReader, th);
                            throw th2;
                        }
                    }
                } finally {
                    AbstractC40851qU.A00();
                }
            case 3:
                return A06(this);
            case 4:
                return ((C56S) this.A00).A02();
            case 5:
                return A04(this);
            case 6:
                NP9 np9 = (NP9) this.A01;
                C46219Lu4 c46219Lu4 = (C46219Lu4) C273418w.A0D(np9.A0D);
                OXY oxy = (OXY) this.A00;
                String name = oxy.getName();
                c46219Lu4.A09(name);
                ImmutableMap immutableMapAne = oxy.Ane();
                ((C46219Lu4) C273418w.A0D(np9.A0D)).A08(name);
                return immutableMapAne;
            case 7:
                C48677NGu c48677NGu = (C48677NGu) this.A01;
                ImmutableList immutableListA01 = c48677NGu.A01();
                int size = immutableListA01.size();
                for (int i6 = 0; i6 < size; i6++) {
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("screenshot-%d.png", Integer.valueOf(i6));
                    Map map = (Map) this.A00;
                    C24750yX.A0F(map);
                    AbstractC93734aB.A1S(((BugReportAttachment) immutableListA01.get(i6)).A00(), strLocaleSafe2, map);
                    C24750yX.A0F(strLocaleSafe2);
                    c48677NGu.A04(strLocaleSafe2);
                }
                break;
            case 8:
                C48677NGu c48677NGu2 = (C48677NGu) this.A01;
                BugReportAttachment bugReportAttachment = c48677NGu2.A0J;
                if (bugReportAttachment != null) {
                    Map map2 = (Map) this.A00;
                    C24750yX.A0F(map2);
                    map2.put("screencast.mp4", bugReportAttachment.A00().toString());
                    c48677NGu2.A04("screencast.mp4");
                    break;
                }
                break;
            case 9:
                C48677NGu c48677NGu3 = (C48677NGu) this.A01;
                ImmutableList immutableListA02 = c48677NGu3.A02();
                int size2 = immutableListA02.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("video-%d.mp4", Integer.valueOf(i7));
                    Map map3 = (Map) this.A00;
                    C24750yX.A0F(map3);
                    AbstractC93734aB.A1S(((BugReportAttachment) immutableListA02.get(i7)).A00(), strLocaleSafe3, map3);
                    C24750yX.A0F(strLocaleSafe3);
                    c48677NGu3.A04(strLocaleSafe3);
                }
                break;
            case 10:
                return A05(this);
            case 11:
                FBCreditCardFormApi fBCreditCardFormApi = (FBCreditCardFormApi) this.A01;
                return fBCreditCardFormApi.A03.A00(fBCreditCardFormApi.A05, null, this.A00);
            case 12:
                FBCreditCardFormApi fBCreditCardFormApi2 = (FBCreditCardFormApi) this.A01;
                Object objA00 = fBCreditCardFormApi2.A03.A00(fBCreditCardFormApi2.A06, null, this.A00);
                C24750yX.A0C(objA00);
                return objA00;
            case 13:
                C1I5 c1i5 = (C1I5) this.A00;
                C4E9 c4e9 = c1i5.A01;
                C54642c5 c54642c5 = (C54642c5) this.A01;
                String str4 = c54642c5.A00;
                C4EH c4eh = (C4EH) c4e9;
                char c = 0;
                C4G3 c4g3A06 = c4eh.A06();
                if (c4g3A06 == null) {
                    c54912caA00 = null;
                    if (c == 0) {
                        if (c != 1) {
                            int i8 = 3;
                            if (c != 2) {
                                z = false;
                                i8 = 4;
                            } else {
                                List list = AbstractC54662c7.A00;
                                if (!list.contains(c54642c5)) {
                                    if (c4e9.A01()) {
                                        list.add(c54642c5);
                                        Object obj = c1i5.A02.get();
                                        C24750yX.A0C(obj);
                                        ((Executor) obj).execute(new OB9(c54642c5, c1i5));
                                    } else {
                                        c4e9.A00(-2147483640);
                                    }
                                }
                                z = true;
                            }
                            c4e9.A00(i8);
                            AbstractC54662c7.A01.remove(c54642c5);
                            C4G3 c4g3A062 = c4eh.A06();
                            if (c4g3A062 == null || (fileBAj = c4g3A062.BAj(c4eh.A07())) == null) {
                                fileBAj = null;
                            } else {
                                c4eh.A04().A01(fileBAj);
                            }
                            if (fileBAj == null) {
                                cls = C1I5.class;
                                objArr = new Object[]{z ? "OLD" : "LATEST"};
                                str = "Unable to get file path for %s file";
                            } else {
                                if (fileBAj.isFile()) {
                                    c4e9.A00(z ? 6 : -2147483641);
                                    return new C54912ca(fileBAj, c54642c5.A01, str4, z);
                                }
                                cls = C1I5.class;
                                objArr = new Object[]{z ? "OLD" : "LATEST"};
                                str = "File wasn't a file for %s file";
                            }
                            C18960nH.A0D(cls, str, objArr);
                            return null;
                        }
                        c4e9.A00(2);
                        c54912caA00 = null;
                        if (c4e9.A01()) {
                            c4e9.A00(-2147483640);
                        } else {
                            c54912caA00 = C1I5.A00(c54642c5, c1i5);
                        }
                    } else {
                        c4e9.A00(1);
                    }
                } else {
                    if (c4g3A06.BAj(c4eh.A07()) != null) {
                        C1I3 c1i3A04 = c4eh.A04();
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c1i3A04.A02.A00.get();
                        C28051Cd c28051CdA00 = c1i3A04.A01;
                        if (c28051CdA00 == null) {
                            c28051CdA00 = c1i3A04.A00("md5");
                            c1i3A04.A01 = c28051CdA00;
                            if (c28051CdA00 == null) {
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                        }
                        String strBGH = fbSharedPreferences.BGH(c28051CdA00);
                        if (strBGH != null) {
                            c = 3;
                            if (!strBGH.equals(str4)) {
                                c = 2;
                            }
                            c54912caA00 = null;
                            if (c == 0) {
                            }
                        }
                    }
                    c4e9.A00(2);
                    c54912caA00 = null;
                    if (c4e9.A01()) {
                    }
                }
                AbstractC54662c7.A01.remove(c54642c5);
                return c54912caA00;
            case 14:
                NjE njE = (NjE) this.A01;
                CallerContext callerContext = NjE.A05;
                ((C1UK) C273418w.A0D(njE.A03)).A06(NjE.A05, (C49486Np7) C273418w.A0D(njE.A02), this.A00);
                return OperationResult.A00;
            case 15:
                return ((C48311Mz4) C273418w.A0D(((N24) ((C0M4) this.A01).get()).A01)).A00(C56Y.A07);
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            default:
                return A07(this, i2);
            case 21:
                HashMap map4 = new HashMap();
                for (Account account : (Account[]) this.A00) {
                    String strA02 = ((C44984LFy) this.A01).A02(account);
                    String str5 = account.name;
                    if (strA02 == null) {
                        strA02 = "";
                    }
                    map4.put(str5, strA02);
                }
                return map4;
        }
        return C0Es.A00;
    }

    public L7R(FbUserSession fbUserSession, MUZ muz, int i) {
        this.f2633$t = i;
        this.A01 = muz;
        this.A00 = fbUserSession;
    }

    @NeverInline
    public L7R(Object obj, Object obj2, int i) {
        this.f2633$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public L7R(Account account, C44984LFy c44984LFy) {
        this.f2633$t = 22;
        this.A01 = c44984LFy;
        this.A00 = account;
    }
}
