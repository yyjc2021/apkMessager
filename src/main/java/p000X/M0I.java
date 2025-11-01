package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M0I extends NMD {
    public C0M4 A00;
    public NPR A01;
    public boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:217:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0129 A[PHI: r11 r12 r13 r14 r15 r16 r17 r18 r19
      0x0129: PHI (r11v1 boolean) = (r11v0 boolean), (r11v11 boolean), (r11v11 boolean) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v10 java.lang.String), (r12v10 java.lang.String) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v7 java.lang.String), (r13v7 java.lang.String) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r14v2 boolean) = (r14v1 boolean), (r14v6 boolean), (r14v6 boolean) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v6 java.lang.String), (r15v6 java.lang.String) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r16v2 java.lang.String) = (r16v1 java.lang.String), (r16v6 java.lang.String), (r16v6 java.lang.String) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r17v3 boolean) = (r17v2 boolean), (r17v7 boolean), (r17v7 boolean) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r18v3 java.lang.String) = (r18v2 java.lang.String), (r18v7 java.lang.String), (r18v7 java.lang.String) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r19v3 java.lang.String) = (r19v2 java.lang.String), (r19v7 java.lang.String), (r19v7 java.lang.String) binds: [B:317:0x03eb, B:225:0x0120, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x012c A[PHI: r10 r11 r12 r13 r14 r15 r16 r17 r18 r19
      0x012c: PHI (r10v7 boolean) = (r10v0 boolean), (r10v8 boolean) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r11v10 boolean) = (r11v1 boolean), (r11v11 boolean) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r12v9 java.lang.String) = (r12v1 java.lang.String), (r12v10 java.lang.String) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r13v6 java.lang.String) = (r13v1 java.lang.String), (r13v7 java.lang.String) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r14v5 boolean) = (r14v2 boolean), (r14v6 boolean) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r15v5 java.lang.String) = (r15v2 java.lang.String), (r15v6 java.lang.String) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r16v5 java.lang.String) = (r16v2 java.lang.String), (r16v6 java.lang.String) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r17v6 boolean) = (r17v3 boolean), (r17v7 boolean) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r18v6 java.lang.String) = (r18v3 java.lang.String), (r18v7 java.lang.String) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x012c: PHI (r19v6 java.lang.String) = (r19v3 java.lang.String), (r19v7 java.lang.String) binds: [B:229:0x012a, B:227:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0139 A[PHI: r10 r11 r12 r13 r14 r15 r16 r17 r18 r19
      0x0139: PHI (r10v6 boolean) = (r10v0 boolean), (r10v7 boolean) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r11v9 boolean) = (r11v1 boolean), (r11v10 boolean) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r12v8 java.lang.String) = (r12v1 java.lang.String), (r12v9 java.lang.String) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r13v5 java.lang.String) = (r13v1 java.lang.String), (r13v6 java.lang.String) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r14v4 boolean) = (r14v2 boolean), (r14v5 boolean) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r15v4 java.lang.String) = (r15v2 java.lang.String), (r15v5 java.lang.String) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r16v4 java.lang.String) = (r16v2 java.lang.String), (r16v5 java.lang.String) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r17v5 boolean) = (r17v3 boolean), (r17v6 boolean) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r18v5 java.lang.String) = (r18v3 java.lang.String), (r18v6 java.lang.String) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r19v5 java.lang.String) = (r19v3 java.lang.String), (r19v6 java.lang.String) binds: [B:229:0x012a, B:231:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x014d A[PHI: r2 r5
      0x014d: PHI (r2v29 X.LkI) = (r2v7 X.LkI), (r2v30 X.LkI) binds: [B:239:0x014b, B:237:0x0147] A[DONT_GENERATE, DONT_INLINE]
      0x014d: PHI (r5v11 java.lang.String) = (r5v1 java.lang.String), (r5v12 java.lang.String) binds: [B:239:0x014b, B:237:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0156 A[PHI: r2 r5
      0x0156: PHI (r2v28 X.LkI) = (r2v7 X.LkI), (r2v29 X.LkI) binds: [B:239:0x014b, B:241:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r5v10 java.lang.String) = (r5v1 java.lang.String), (r5v11 java.lang.String) binds: [B:239:0x014b, B:241:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x015a A[PHI: r2 r4 r5
      0x015a: PHI (r2v8 X.LkI) = (r2v28 X.LkI), (r2v29 X.LkI) binds: [B:243:0x0158, B:241:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r4v4 java.lang.String) = (r4v13 java.lang.String), (r4v14 java.lang.String) binds: [B:243:0x0158, B:241:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r5v2 java.lang.String) = (r5v10 java.lang.String), (r5v11 java.lang.String) binds: [B:243:0x0158, B:241:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0163 A[PHI: r2 r4 r5
      0x0163: PHI (r2v27 X.LkI) = (r2v8 X.LkI), (r2v28 X.LkI) binds: [B:245:0x0161, B:243:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0163: PHI (r4v12 java.lang.String) = (r4v4 java.lang.String), (r4v13 java.lang.String) binds: [B:245:0x0161, B:243:0x0158] A[DONT_GENERATE, DONT_INLINE]
      0x0163: PHI (r5v9 java.lang.String) = (r5v2 java.lang.String), (r5v10 java.lang.String) binds: [B:245:0x0161, B:243:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0167 A[PHI: r2 r3 r4 r5
      0x0167: PHI (r2v25 X.LkI) = (r2v8 X.LkI), (r2v27 X.LkI) binds: [B:245:0x0161, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]
      0x0167: PHI (r3v8 java.lang.String) = (r3v4 java.lang.String), (r3v9 java.lang.String) binds: [B:245:0x0161, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]
      0x0167: PHI (r4v11 java.lang.String) = (r4v4 java.lang.String), (r4v12 java.lang.String) binds: [B:245:0x0161, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]
      0x0167: PHI (r5v8 java.lang.String) = (r5v2 java.lang.String), (r5v9 java.lang.String) binds: [B:245:0x0161, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0171 A[PHI: r3 r4 r5
      0x0171: PHI (r3v5 java.lang.String) = (r3v8 java.lang.String), (r3v9 java.lang.String) binds: [B:249:0x016f, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r4v5 java.lang.String) = (r4v11 java.lang.String), (r4v12 java.lang.String) binds: [B:249:0x016f, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]
      0x0171: PHI (r5v3 java.lang.String) = (r5v8 java.lang.String), (r5v9 java.lang.String) binds: [B:249:0x016f, B:247:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03e5 A[PHI: r17 r18 r19
      0x03e5: PHI (r17v1 boolean) = (r17v0 boolean), (r17v9 boolean) binds: [B:311:0x03e1, B:205:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x03e5: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v9 java.lang.String) binds: [B:311:0x03e1, B:205:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x03e5: PHI (r19v1 java.lang.String) = (r19v0 java.lang.String), (r19v9 java.lang.String) binds: [B:311:0x03e1, B:205:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03ea A[PHI: r14 r15 r16 r17 r18 r19
      0x03ea: PHI (r14v1 boolean) = (r14v0 boolean), (r14v7 boolean) binds: [B:314:0x03e6, B:216:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x03ea: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v7 java.lang.String) binds: [B:314:0x03e6, B:216:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x03ea: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v7 java.lang.String) binds: [B:314:0x03e6, B:216:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x03ea: PHI (r17v2 boolean) = (r17v1 boolean), (r17v8 boolean) binds: [B:314:0x03e6, B:216:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x03ea: PHI (r18v2 java.lang.String) = (r18v1 java.lang.String), (r18v8 java.lang.String) binds: [B:314:0x03e6, B:216:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x03ea: PHI (r19v2 java.lang.String) = (r19v1 java.lang.String), (r19v8 java.lang.String) binds: [B:314:0x03e6, B:216:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, M0I m0i) throws Resources.NotFoundException {
        C45907LmD c45907LmD;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        EnumC46642MIy enumC46642MIy;
        C45794LkI c45794LkI;
        String strA0t;
        String strA0t2;
        boolean z5;
        String str;
        ImageView imageViewA0k;
        View viewFindViewById;
        TextView textViewA0D;
        C0DK c0dk;
        View viewFindViewById2;
        C45590LgV c45590LgVA0x;
        C45592LgX c45592LgXA0z;
        String strA0l = null;
        String strA0t3 = null;
        String strA0l2 = null;
        String strA0t4 = null;
        String strA0t5 = null;
        String strA0t6 = null;
        NH0 nh0 = m0i.A0G;
        if (!"COPLAY".equals(nh0.A0L)) {
            Intent intentA0E = C18N.A0E(context, QuicksilverSandboxConsentBottomSheetActivity.class);
            C48215Mw4 c48215Mw4 = nh0.A09;
            if (c48215Mw4 != null && (c45907LmD = c48215Mw4.A0C) != null) {
                intentA0E.putExtra("app_id", c48215Mw4.A0f);
                if (c45907LmD.A0z() != null) {
                    intentA0E.putExtra("real_profile_name", c45907LmD.A0z().A0t(1331805594));
                    intentA0E.putExtra("real_profile_picture_url", c45907LmD.A0z().A0t(-1673917926));
                }
                if (c45907LmD.A10() != null && c45907LmD.A10().A0w() != null) {
                    intentA0E.putExtra("gaming_profile_name", c45907LmD.A10().A0l());
                    intentA0E.putExtra("gaming_profile_picture_url", c45907LmD.A10().A0w().A0t(-428647082));
                }
                if (c45907LmD.hasFieldValue(-1452525826)) {
                    intentA0E.putExtra("should_show_horizon_profile", c45907LmD.getBooleanValue(-1452525826));
                }
                intentA0E.putExtra("zero_permission_onboarding_flow", String.valueOf(c45907LmD.A0h(EnumC46642MIy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1355779168)));
                if (c45907LmD.A0x() != null) {
                    intentA0E.putExtra("horizon_profile_name", c45907LmD.A0x().A0l());
                    intentA0E.putExtra("horizon_profile_picture_url", c45907LmD.A0x().A0t(-1673917926));
                }
                C45794LkI c45794LkI2 = c48215Mw4.A0G;
                if (c45794LkI2 != null) {
                    intentA0E.putExtra("sbx_onboarding_learn_more_cta_redirect_url", c45794LkI2.A0t(651411530));
                    intentA0E.putExtra("sbx_onboarding_game_privacy_cta_redirect_url", c45794LkI2.A0t(-1123394593));
                    intentA0E.putExtra("sbx_onboarding_eu_resident_disclosure_cta_redirect_url", c45794LkI2.A0t(-765175970));
                    intentA0E.putExtra("sbx_onboarding_show_eu_resident_disclosure_cta", c45794LkI2.getBooleanValue(200503007));
                }
            }
            AbstractC22359AkK.A16(context, intentA0E);
            return;
        }
        QuicksilverWebviewService quicksilverWebviewServiceA00 = ((C48412N3v) C272118f.A01(132789)).A00();
        if (quicksilverWebviewServiceA00 != null) {
            Activity activityA0D = ((C1GO) C273418w.A0D(quicksilverWebviewServiceA00.A0g)).A0D();
            ContextThemeWrapper contextThemeWrapper = quicksilverWebviewServiceA00.A03;
            if (contextThemeWrapper == null) {
                contextThemeWrapper = new ContextThemeWrapper(quicksilverWebviewServiceA00, C01942._name_removed__res_0x7f1f0310);
                quicksilverWebviewServiceA00.A03 = contextThemeWrapper;
            }
            if (activityA0D instanceof FbFragmentActivity) {
                FbUserSession fbUserSessionA0K = C18P.A0K();
                int iA0A = AbstractC165627oS.A0A(activityA0D, fbUserSessionA0K, 1);
                NFY nfy = new NFY();
                nfy.A00 = activityA0D;
                nfy.A01 = contextThemeWrapper;
                nfy.A04 = fbUserSessionA0K;
                nfy.A0C = C273518x.A00(iA0A);
                nfy.A0D = C273518x.A00(131979);
                nfy.A0A = C273518x.A00(115091);
                nfy.A09 = ECF.A0a();
                nfy.A08 = C27791Ba.A00(activityA0D, 65619);
                EnumC46642MIy enumC46642MIy2 = EnumC46642MIy.STANDARD;
                nfy.A03 = enumC46642MIy2;
                nfy.A0B = AbstractC44813L6s.A0G();
                nfy.A02 = AbstractC41929Jru.A01(nfy.A01).getResources();
                String str2 = nfy.A0F;
                if (str2 == null) {
                    str2 = ConstantsKt.CAMERA_ID_FRONT;
                }
                nfy.A0E = new N0K(MKO.SBX_ONBOARDING, str2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                quicksilverWebviewServiceA00.A0R = nfy;
                NH0 nh02 = quicksilverWebviewServiceA00.A0E;
                C48215Mw4 c48215Mw42 = nh02 != null ? nh02.A09 : null;
                C45907LmD c45907LmD2 = c48215Mw42 != null ? c48215Mw42.A0C : null;
                if (c45907LmD2 == null || (c45592LgXA0z = c45907LmD2.A0z()) == null) {
                    z = false;
                    if (c45907LmD2 == null) {
                        z2 = false;
                        if (c45907LmD2 != null) {
                            c45590LgVA0x = c45907LmD2.A0x();
                            if (c45590LgVA0x == null) {
                                strA0l = c45590LgVA0x.A0l();
                                if (strA0l == null) {
                                    strA0l = "";
                                }
                                strA0t3 = c45590LgVA0x.A0t(-1673917926);
                                if (strA0t3 == null) {
                                    strA0t3 = "";
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                z3 = true;
                            } else {
                                z3 = false;
                                if (c45907LmD2 == null) {
                                    z4 = false;
                                    if (c45907LmD2 != null) {
                                        enumC46642MIy = (EnumC46642MIy) c45907LmD2.A0h(EnumC46642MIy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1355779168);
                                        if (enumC46642MIy == null) {
                                            enumC46642MIy = enumC46642MIy2;
                                        }
                                    }
                                }
                            }
                            if (!c45907LmD2.hasFieldValue(-1452525826)) {
                                z4 = true;
                                if (!c45907LmD2.getBooleanValue(-1452525826)) {
                                }
                            }
                        }
                    }
                    if (c48215Mw42 == null) {
                        c45794LkI = c48215Mw42.A0G;
                        if (c45794LkI != null && (strA0t = c45794LkI.A0t(651411530)) != null) {
                            strA0t = c45794LkI.A0t(-1123394593);
                            if (strA0t == null) {
                                strA0t = "";
                                if (c45794LkI != null) {
                                    strA0t2 = c45794LkI.A0t(-765175970);
                                    if (strA0t2 == null) {
                                        strA0t2 = "";
                                        if (c45794LkI != null) {
                                            z5 = c45794LkI.getBooleanValue(200503007);
                                        }
                                    }
                                }
                            }
                        }
                        if (c48215Mw42 == null || (str = c48215Mw42.A0f) == null) {
                            str = "";
                        }
                        nfy.A0F = str;
                        String str3 = null;
                        if (z) {
                            str3 = strA0t5;
                        }
                        nfy.A0N = str3;
                        String str4 = null;
                        if (z) {
                            str4 = strA0t6;
                        }
                        nfy.A0O = str4;
                        String str5 = null;
                        if (z2) {
                            str5 = strA0l2;
                        }
                        nfy.A0I = str5;
                        String str6 = null;
                        if (z2) {
                            str6 = strA0t4;
                        }
                        nfy.A0J = str6;
                        String str7 = null;
                        if (z3) {
                            str7 = strA0l;
                        }
                        nfy.A0K = str7;
                        nfy.A0L = z3 ? strA0t3 : null;
                        nfy.A0R = z4;
                        nfy.A03 = enumC46642MIy;
                        nfy.A0M = strA0t;
                        nfy.A0H = strA0t;
                        nfy.A0G = strA0t2;
                        nfy.A0S = z5;
                        View viewInflate = View.inflate(AbstractC41929Jru.A01(nfy.A01), C01932._name_removed__res_0x7f1e06a4, null);
                        C24750yX.A0F(viewInflate);
                        Activity activity = nfy.A00;
                        C41892JrD c41892JrD = new C41892JrD(activity, viewInflate, null, null, null, null, AbstractC22352AkD.A0L(AbstractC41929Jru.A01(activity)), C0RG.A00, null, "", null, new C29976E3r(nfy, 41), null, 0, false, false);
                        c41892JrD.A03();
                        C273418w c273418wA00 = C273518x.A00(115091);
                        imageViewA0k = AbstractC36435HSq.A0k(viewInflate, R.id._name_removed__res_0x7f0b027d);
                        TextView textViewA0D2 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b07e8);
                        if (imageViewA0k == null || textViewA0D2 == null) {
                            nfy.A02(false);
                        } else {
                            Resources resources = nfy.A02;
                            String strA0k = AbstractC93744aC.A0k(resources, 2132031323);
                            imageViewA0k.setImageDrawable(((K4Z) C273418w.A0D(c273418wA00)).A03(nfy.A00, SY2.ABU));
                            C0DK c0dk2 = new C0DK(resources);
                            c0dk2.A03(strA0k);
                            String string = resources.getString(2132031324);
                            String str8 = nfy.A0M;
                            EnumC46648MKa enumC46648MKa = EnumC46648MKa.HEXBOLT_STATEMENT_LEARN_MORE_CTA;
                            nfy.A0E.A00(enumC46648MKa, "impression");
                            c0dk2.A04(string, "[cta]", new Object[]{new C44996LIr(nfy, enumC46648MKa, str8, 2)}, 33);
                            SpannableString spannableStringA00 = c0dk2.A00();
                            AbstractC36439HSu.A1E(textViewA0D2);
                            textViewA0D2.setText(spannableStringA00);
                        }
                        viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1477);
                        View viewFindViewById3 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1479);
                        ThreadTileView threadTileView = (ThreadTileView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b11c9);
                        ImageView imageViewA0k2 = AbstractC36435HSq.A0k(viewInflate, R.id._name_removed__res_0x7f0b0451);
                        nfy.A05 = (GlyphView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b11c8);
                        C273418w.A0G(nfy.A0B);
                        if (C18N.A1X(ECJ.A0S(), 36311088086977203L) && (viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b05a9)) != null) {
                            viewFindViewById2.setVisibility(0);
                            ViewOnClickListenerC48815NbS.A01(viewFindViewById2, nfy, 57);
                        }
                        String str9 = nfy.A0O;
                        if (viewFindViewById == null || viewFindViewById3 == null || threadTileView == null || imageViewA0k2 == null || str9 == null) {
                            nfy.A02(false);
                        } else {
                            viewFindViewById.setBackground(AbstractC203609l5.A00(C0CS.A00(AbstractC41929Jru.A01(nfy.A01), 8.0f), AbstractC22353AkE.A03(AbstractC41929Jru.A01(nfy.A01), EnumC41571rt.A08)));
                            threadTileView.A01(((C34143G8v) AbstractC93744aC.A0c(AbstractC41929Jru.A01(nfy.A01), 1, 100068)).A00(C0C4.A04(str9), C1C4.A01(ImmutableList.builder())));
                            imageViewA0k2.setImageDrawable(((K4Z) C273418w.A0D(nfy.A0A)).A03(AbstractC41929Jru.A01(nfy.A01), SY2.A5P));
                            viewFindViewById.setClickable(true);
                            ViewOnClickListenerC48816NbT.A00(viewFindViewById, viewInflate, nfy, 43);
                            NFY.A00(viewInflate, (!nfy.A0R || nfy.A0K == null || nfy.A0L == null) ? EnumC46568MFv.A04 : EnumC46568MFv.A03, nfy, "FRIENDS_AND_MUTUAL_GAME_PLAYERS", null, null);
                        }
                        textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b042f);
                        if (textViewA0D == null) {
                            nfy.A02(false);
                        } else {
                            boolean z6 = nfy.A0S;
                            Resources resources2 = nfy.A02;
                            C24750yX.A0B(resources2);
                            if (z6) {
                                c0dk = new C0DK(resources2);
                                c0dk.A03(resources2.getString(2132031321));
                                String string2 = resources2.getString(2132031319);
                                String str10 = nfy.A0H;
                                EnumC46648MKa enumC46648MKa2 = EnumC46648MKa.GAMING_PRIVACY_CTA;
                                nfy.A0E.A00(enumC46648MKa2, "impression");
                                c0dk.A04(string2, "[game_privacy_cta]", new Object[]{new C44996LIr(nfy, enumC46648MKa2, str10, 2)}, 33);
                                String string3 = resources2.getString(2132031322);
                                String str11 = nfy.A0G;
                                EnumC46648MKa enumC46648MKa3 = EnumC46648MKa.EU_RESIDENT_DISCLOSURE_CTA;
                                nfy.A0E.A00(enumC46648MKa3, "impression");
                                c0dk.A04(string3, "[eu_resident_disclosure_cta]", new Object[]{new C44996LIr(nfy, enumC46648MKa3, str11, 2)}, 33);
                            } else {
                                c0dk = new C0DK(resources2);
                                c0dk.A03(resources2.getString(2132031320));
                                String string4 = resources2.getString(2132031319);
                                String str12 = nfy.A0H;
                                EnumC46648MKa enumC46648MKa4 = EnumC46648MKa.GAMING_PRIVACY_CTA;
                                nfy.A0E.A00(enumC46648MKa4, "impression");
                                c0dk.A04(string4, "[game_privacy_cta]", new Object[]{new C44996LIr(nfy, enumC46648MKa4, str12, 2)}, 33);
                            }
                            SpannableString spannableStringA002 = c0dk.A00();
                            AbstractC36439HSu.A1E(textViewA0D);
                            textViewA0D.setText(spannableStringA002);
                        }
                        nfy.A06 = c41892JrD;
                    }
                    c45794LkI = null;
                    String strA0t7 = "";
                    if (c45794LkI == null) {
                    }
                    if (c48215Mw42 == null) {
                        str = "";
                    }
                    nfy.A0F = str;
                    String str32 = null;
                    if (z) {
                    }
                    nfy.A0N = str32;
                    String str42 = null;
                    if (z) {
                    }
                    nfy.A0O = str42;
                    String str52 = null;
                    if (z2) {
                    }
                    nfy.A0I = str52;
                    String str62 = null;
                    if (z2) {
                    }
                    nfy.A0J = str62;
                    String str72 = null;
                    if (z3) {
                    }
                    nfy.A0K = str72;
                    nfy.A0L = z3 ? strA0t3 : null;
                    nfy.A0R = z4;
                    nfy.A03 = enumC46642MIy;
                    nfy.A0M = strA0t7;
                    nfy.A0H = strA0t;
                    nfy.A0G = strA0t2;
                    nfy.A0S = z5;
                    View viewInflate2 = View.inflate(AbstractC41929Jru.A01(nfy.A01), C01932._name_removed__res_0x7f1e06a4, null);
                    C24750yX.A0F(viewInflate2);
                    Activity activity2 = nfy.A00;
                    C41892JrD c41892JrD2 = new C41892JrD(activity2, viewInflate2, null, null, null, null, AbstractC22352AkD.A0L(AbstractC41929Jru.A01(activity2)), C0RG.A00, null, "", null, new C29976E3r(nfy, 41), null, 0, false, false);
                    c41892JrD2.A03();
                    C273418w c273418wA002 = C273518x.A00(115091);
                    imageViewA0k = AbstractC36435HSq.A0k(viewInflate2, R.id._name_removed__res_0x7f0b027d);
                    TextView textViewA0D22 = ECF.A0D(viewInflate2, R.id._name_removed__res_0x7f0b07e8);
                    if (imageViewA0k == null) {
                        nfy.A02(false);
                    }
                    viewFindViewById = viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1477);
                    View viewFindViewById32 = viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1479);
                    ThreadTileView threadTileView2 = (ThreadTileView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b11c9);
                    ImageView imageViewA0k22 = AbstractC36435HSq.A0k(viewInflate2, R.id._name_removed__res_0x7f0b0451);
                    nfy.A05 = (GlyphView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b11c8);
                    C273418w.A0G(nfy.A0B);
                    if (C18N.A1X(ECJ.A0S(), 36311088086977203L)) {
                        viewFindViewById2.setVisibility(0);
                        ViewOnClickListenerC48815NbS.A01(viewFindViewById2, nfy, 57);
                    }
                    String str92 = nfy.A0O;
                    if (viewFindViewById == null) {
                        nfy.A02(false);
                    }
                    textViewA0D = ECF.A0D(viewInflate2, R.id._name_removed__res_0x7f0b042f);
                    if (textViewA0D == null) {
                    }
                    nfy.A06 = c41892JrD2;
                }
                strA0t5 = c45592LgXA0z.A0t(1331805594);
                if (strA0t5 == null) {
                    strA0t5 = "";
                }
                strA0t6 = c45592LgXA0z.A0t(-1673917926);
                if (strA0t6 == null) {
                    strA0t6 = "";
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                z = true;
                C45869LlY c45869LlYA10 = c45907LmD2.A10();
                if (c45869LlYA10 != null) {
                    strA0l2 = c45869LlYA10.A0l();
                    if (strA0l2 == null) {
                        strA0l2 = "";
                    }
                    LgY lgYA0w = c45869LlYA10.A0w();
                    if (lgYA0w == null || (strA0t4 = lgYA0w.A0t(-428647082)) == null) {
                        strA0t4 = "";
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    z2 = true;
                }
                c45590LgVA0x = c45907LmD2.A0x();
                if (c45590LgVA0x == null) {
                }
                if (!c45907LmD2.hasFieldValue(-1452525826)) {
                }
                if (c48215Mw42 == null) {
                }
                String strA0t72 = "";
                if (c45794LkI == null) {
                }
                if (c48215Mw42 == null) {
                }
                nfy.A0F = str;
                String str322 = null;
                if (z) {
                }
                nfy.A0N = str322;
                String str422 = null;
                if (z) {
                }
                nfy.A0O = str422;
                String str522 = null;
                if (z2) {
                }
                nfy.A0I = str522;
                String str622 = null;
                if (z2) {
                }
                nfy.A0J = str622;
                String str722 = null;
                if (z3) {
                }
                nfy.A0K = str722;
                nfy.A0L = z3 ? strA0t3 : null;
                nfy.A0R = z4;
                nfy.A03 = enumC46642MIy;
                nfy.A0M = strA0t72;
                nfy.A0H = strA0t;
                nfy.A0G = strA0t2;
                nfy.A0S = z5;
                View viewInflate22 = View.inflate(AbstractC41929Jru.A01(nfy.A01), C01932._name_removed__res_0x7f1e06a4, null);
                C24750yX.A0F(viewInflate22);
                Activity activity22 = nfy.A00;
                C41892JrD c41892JrD22 = new C41892JrD(activity22, viewInflate22, null, null, null, null, AbstractC22352AkD.A0L(AbstractC41929Jru.A01(activity22)), C0RG.A00, null, "", null, new C29976E3r(nfy, 41), null, 0, false, false);
                c41892JrD22.A03();
                C273418w c273418wA0022 = C273518x.A00(115091);
                imageViewA0k = AbstractC36435HSq.A0k(viewInflate22, R.id._name_removed__res_0x7f0b027d);
                TextView textViewA0D222 = ECF.A0D(viewInflate22, R.id._name_removed__res_0x7f0b07e8);
                if (imageViewA0k == null) {
                }
                viewFindViewById = viewInflate22.findViewById(R.id._name_removed__res_0x7f0b1477);
                View viewFindViewById322 = viewInflate22.findViewById(R.id._name_removed__res_0x7f0b1479);
                ThreadTileView threadTileView22 = (ThreadTileView) viewInflate22.findViewById(R.id._name_removed__res_0x7f0b11c9);
                ImageView imageViewA0k222 = AbstractC36435HSq.A0k(viewInflate22, R.id._name_removed__res_0x7f0b0451);
                nfy.A05 = (GlyphView) viewInflate22.findViewById(R.id._name_removed__res_0x7f0b11c8);
                C273418w.A0G(nfy.A0B);
                if (C18N.A1X(ECJ.A0S(), 36311088086977203L)) {
                }
                String str922 = nfy.A0O;
                if (viewFindViewById == null) {
                }
                textViewA0D = ECF.A0D(viewInflate22, R.id._name_removed__res_0x7f0b042f);
                if (textViewA0D == null) {
                }
                nfy.A06 = c41892JrD22;
            }
        }
    }
}
