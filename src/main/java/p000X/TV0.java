package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.recentemoji.RecentEmojiSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.regularpowerup.RegularPowerUpSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.sticker.StickerSearchSuggestionRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.views.SuggestedRowTitleView;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TV0 {
    public int A00;
    public Context A01;
    public EditText A02;
    public C0X0 A03;
    public LifecycleOwner A04;
    public FbUserSession A05;
    public C4H2 A06;
    public AbstractC90674Kz A07;
    public C1YE A08;
    public TFW A09;
    public AvatarSearchSuggestedRow A0A;
    public AvatarPowerUpSuggestedRow A0B;
    public GenAiSearchSuggestedRow A0C;
    public RecentEmojiSuggestedRow A0D;
    public RegularPowerUpSuggestedRow A0E;
    public StickerSearchSuggestionRow A0F;
    public StickerHintSuggestedRow A0G;
    public Function0 A0H;
    public String[] A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;

    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0 A[Catch: Exception -> 0x00fa, all -> 0x0100, TRY_ENTER, TryCatch #1 {Exception -> 0x00fa, blocks: (B:48:0x0016, B:50:0x001a, B:52:0x0020, B:60:0x003a, B:62:0x0051, B:64:0x0068, B:67:0x0083, B:70:0x00f3, B:71:0x00f7, B:69:0x00f0, B:53:0x0025, B:55:0x002b, B:57:0x002f, B:58:0x0034), top: B:83:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.avatar.AvatarSearchSuggestedRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = tv0.A05;
                        EditText editText = tv0.A02;
                        C34331dm c34331dmA0F = ECJ.A0F(fbUserSession);
                        C271918d c271918dA00 = C271918d.A00(68078);
                        if (c34331dmA0F.A03(fbUserSession, 15) && C18N.A1X(AbstractC93744aC.A0L(((C136276a9) c271918dA00.get()).A00), 36313531877104913L)) {
                            if (!C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(((C136276a9) c271918dA00.get()).A00), 36313531877235986L) && editText != null) {
                                Context context = tv0.A01;
                                TFW tfw = tv0.A09;
                                C18O.A1L(context, 1, tfw);
                                AvatarSearchSuggestedRow avatarSearchSuggestedRow = new AvatarSearchSuggestedRow();
                                avatarSearchSuggestedRow.A01 = context;
                                avatarSearchSuggestedRow.A03 = fbUserSession;
                                avatarSearchSuggestedRow.A04 = AbstractC29061Hl.A02(fbUserSession, 67685);
                                avatarSearchSuggestedRow.A00 = -1;
                                C59236Tkf c59236Tkf = new C59236Tkf(tfw, avatarSearchSuggestedRow);
                                avatarSearchSuggestedRow.A06 = c59236Tkf;
                                C59235Tke c59235Tke = new C59235Tke(tfw, avatarSearchSuggestedRow, 0);
                                avatarSearchSuggestedRow.A07 = c59235Tke;
                                View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0772, (ViewGroup) null);
                                C24750yX.A0K(viewInflate, C18M.A00(4));
                                ViewStub viewStub = (ViewStub) viewInflate;
                                avatarSearchSuggestedRow.A02 = viewStub;
                                SuggestedRowTitleView suggestedRowTitleView = new SuggestedRowTitleView(context, null, 0);
                                suggestedRowTitleView.setText(suggestedRowTitleView.getContext().getText(2132019015));
                                avatarSearchSuggestedRow.A08 = suggestedRowTitleView;
                                AbstractC272018e.A05(115601);
                                C42018Jtu c42018JtuA00 = C41101JcA.A00(viewStub, editText, c59235Tke, c59236Tkf, EnumC39902Iwl.AVATAR_STICKER, null);
                                avatarSearchSuggestedRow.A09 = c42018JtuA00;
                                c42018JtuA00.A09 = C5VY.A06;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                tv0.A0A = avatarSearchSuggestedRow;
                                obj = C1Y5.A02;
                            }
                            tv0.A0J = obj;
                        } else {
                            obj = C1Y5.A03;
                            tv0.A0J = obj;
                        }
                    }
                } catch (Exception e) {
                    tv0.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8 A[Catch: Exception -> 0x00fd, all -> 0x0103, TryCatch #1 {Exception -> 0x00fd, blocks: (B:41:0x0016, B:43:0x001a, B:45:0x0020, B:53:0x003a, B:55:0x0046, B:57:0x00fa, B:56:0x00f8, B:46:0x0025, B:48:0x002b, B:50:0x002f, B:51:0x0034), top: B:69:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        AbstractC272018e.A05(68572);
                        if (C6X6.A00()) {
                            Context context = tv0.A01;
                            FbUserSession fbUserSession = tv0.A05;
                            LifecycleOwner lifecycleOwner = tv0.A04;
                            TFW tfw = tv0.A09;
                            Function0 function0 = tv0.A0H;
                            EditText editText = tv0.A02;
                            C18Q.A0J(1, context, fbUserSession, lifecycleOwner, tfw);
                            C24750yX.A0G(function0, 5);
                            AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = new AvatarPowerUpSuggestedRow();
                            avatarPowerUpSuggestedRow.A02 = fbUserSession;
                            avatarPowerUpSuggestedRow.A01 = lifecycleOwner;
                            avatarPowerUpSuggestedRow.A0D = tfw;
                            avatarPowerUpSuggestedRow.A0F = function0;
                            avatarPowerUpSuggestedRow.A00 = editText;
                            avatarPowerUpSuggestedRow.A09 = AbstractC29061Hl.A02(fbUserSession, 115594);
                            avatarPowerUpSuggestedRow.A08 = C27791Ba.A00(context, 69572);
                            avatarPowerUpSuggestedRow.A07 = C273518x.A00(66918);
                            avatarPowerUpSuggestedRow.A05 = AbstractC29061Hl.A02(fbUserSession, 82677);
                            avatarPowerUpSuggestedRow.A03 = AbstractC29061Hl.A02(fbUserSession, 67685);
                            avatarPowerUpSuggestedRow.A04 = C273518x.A00(69345);
                            avatarPowerUpSuggestedRow.A06 = C273518x.A00(66287);
                            SuggestedRowTitleView suggestedRowTitleView = new SuggestedRowTitleView(context, null, 0);
                            suggestedRowTitleView.setText(context.getText(2132018988));
                            avatarPowerUpSuggestedRow.A0E = suggestedRowTitleView;
                            LithoView lithoView = new LithoView(context);
                            avatarPowerUpSuggestedRow.A0A = lithoView;
                            AbstractC272018e.A05(69458);
                            D3Z d3z = new D3Z(fbUserSession, C0RG.A01);
                            avatarPowerUpSuggestedRow.A0C = d3z;
                            C17700kr c17700kr = C17700kr.A00;
                            C42586KDg c42586KDg = new C42586KDg(avatarPowerUpSuggestedRow);
                            C24750yX.A0G(c17700kr, 2);
                            d3z.A00 = lithoView;
                            d3z.A04 = c17700kr;
                            d3z.A02 = c42586KDg;
                            D3Z.A00(d3z);
                            avatarPowerUpSuggestedRow.A0E.setVisibility(8);
                            avatarPowerUpSuggestedRow.A0A.setVisibility(8);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tv0.A0B = avatarPowerUpSuggestedRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tv0.A0K = obj;
                    }
                } catch (Exception e) {
                    tv0.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0K != C1Y5.A03;
    }

    public static boolean A02(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && C18N.A1X(C146606sq.A00((C146606sq) C272118f.A01(68452)), 36319566307278269L)) {
                        Context context = tv0.A01;
                        FbUserSession fbUserSession = tv0.A05;
                        TFW tfw = tv0.A09;
                        EditText editText = tv0.A02;
                        AbstractC90674Kz abstractC90674Kz = tv0.A07;
                        AbstractC93764aE.A0j(1, context, fbUserSession, tfw);
                        C24750yX.A0G(abstractC90674Kz, 5);
                        GenAiSearchSuggestedRow genAiSearchSuggestedRow = new GenAiSearchSuggestedRow();
                        genAiSearchSuggestedRow.A03 = fbUserSession;
                        genAiSearchSuggestedRow.A06 = AbstractC29061Hl.A02(fbUserSession, 115595);
                        genAiSearchSuggestedRow.A05 = C273518x.A00(68452);
                        genAiSearchSuggestedRow.A04 = C273318u.A00(115587);
                        genAiSearchSuggestedRow.A00 = -1;
                        genAiSearchSuggestedRow.A0A = LightColorScheme.A00();
                        genAiSearchSuggestedRow.A0G = C0RG.A00;
                        genAiSearchSuggestedRow.A0B = new C59167TjV(genAiSearchSuggestedRow, 0);
                        C59234Tkd c59234Tkd = new C59234Tkd(editText, tfw, genAiSearchSuggestedRow);
                        genAiSearchSuggestedRow.A08 = c59234Tkd;
                        C59237Tkg c59237Tkg = new C59237Tkg(tfw, genAiSearchSuggestedRow);
                        genAiSearchSuggestedRow.A09 = c59237Tkg;
                        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0770, (ViewGroup) null);
                        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup viewGroup = (ViewGroup) viewInflate;
                        genAiSearchSuggestedRow.A01 = viewGroup;
                        View viewFindViewById = viewGroup.findViewById(R.id._name_removed__res_0x7f0b093a);
                        C24750yX.A0C(viewFindViewById);
                        genAiSearchSuggestedRow.A0C = (FbTextView) viewFindViewById;
                        View viewFindViewById2 = viewGroup.findViewById(R.id._name_removed__res_0x7f0b093b);
                        C24750yX.A0C(viewFindViewById2);
                        FbTextView fbTextView = (FbTextView) viewFindViewById2;
                        genAiSearchSuggestedRow.A0D = fbTextView;
                        View viewInflate2 = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0772, (ViewGroup) null);
                        C24750yX.A0K(viewInflate2, C18M.A00(4));
                        ViewStub viewStub = (ViewStub) viewInflate2;
                        genAiSearchSuggestedRow.A02 = viewStub;
                        C6XG c6xg = (C6XG) abstractC90674Kz.A00(68549);
                        AbstractC272018e.A05(115601);
                        genAiSearchSuggestedRow.A0E = C41101JcA.A00(viewStub, editText, c59234Tkd, c59237Tkg, EnumC39902Iwl.GENERATED_STICKER, c6xg);
                        if (editText != null) {
                            editText.addTextChangedListener(new TXi(genAiSearchSuggestedRow, 0));
                        }
                        fbTextView.setOnClickListener(new TXt(genAiSearchSuggestedRow, 10));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tv0.A0C = genAiSearchSuggestedRow;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    tv0.A0L = obj;
                } catch (Exception e) {
                    tv0.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8 A[Catch: Exception -> 0x00fc, all -> 0x0102, TryCatch #1 {Exception -> 0x00fc, blocks: (B:45:0x0016, B:47:0x001a, B:49:0x0020, B:57:0x003a, B:59:0x0055, B:63:0x00eb, B:64:0x00f3, B:65:0x00f9, B:62:0x00e8, B:50:0x0025, B:52:0x002b, B:54:0x002f, B:55:0x0034), top: B:77:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.recentemoji.RecentEmojiSuggestedRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = tv0.A05;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(147981);
                        if (C18N.A1X(C1CO.A08(), 36321168327984483L)) {
                            Context context = tv0.A01;
                            TFW tfw = tv0.A09;
                            Function0 function0 = tv0.A0H;
                            EditText editText = tv0.A02;
                            AbstractC93764aE.A0k(2, context, tfw, function0);
                            RecentEmojiSuggestedRow recentEmojiSuggestedRow = new RecentEmojiSuggestedRow();
                            recentEmojiSuggestedRow.A01 = fbUserSession;
                            recentEmojiSuggestedRow.A05 = function0;
                            recentEmojiSuggestedRow.A00 = editText;
                            recentEmojiSuggestedRow.A02 = C273318u.A00(147981);
                            C56456S8h c56456S8h = new C56456S8h(context, null);
                            c56456S8h.A00 = C273318u.A00(65947);
                            c56456S8h.A01 = AbstractC165607oQ.A0K();
                            Resources resources = c56456S8h.getResources();
                            C24750yX.A0C(resources);
                            int iA03 = C0CS.A03(resources, 12.0f + 45.0f);
                            int iA032 = C0CS.A03(resources, 45.0f);
                            C22395Akv c22395Akv = new C22395Akv(c56456S8h, 41);
                            C37501Hrw c37501Hrw = new C37501Hrw();
                            c37501Hrw.A01 = iA03;
                            c37501Hrw.A00 = iA032;
                            c37501Hrw.A04 = c22395Akv;
                            c37501Hrw.A02 = C273518x.A00(100729);
                            c37501Hrw.A03 = C17700kr.A00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c56456S8h.A02 = c37501Hrw;
                            c56456S8h.A19(c37501Hrw);
                            c56456S8h.A1G(new LinearLayoutManager(context, 0, false));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            recentEmojiSuggestedRow.A03 = c56456S8h;
                            SuggestedRowTitleView suggestedRowTitleView = new SuggestedRowTitleView(context, null, 0);
                            suggestedRowTitleView.setText(context.getText(2132022080));
                            recentEmojiSuggestedRow.A04 = suggestedRowTitleView;
                            c56456S8h.A03 = new ED7(1, tfw, recentEmojiSuggestedRow);
                            if (editText != null) {
                                editText.addTextChangedListener(new TXi(recentEmojiSuggestedRow, 1));
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tv0.A0D = recentEmojiSuggestedRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tv0.A0M = obj;
                    }
                } catch (Exception e) {
                    tv0.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x010a A[Catch: Exception -> 0x0131, all -> 0x0137, TryCatch #1 {Exception -> 0x0131, blocks: (B:48:0x0016, B:50:0x001a, B:52:0x0020, B:60:0x003a, B:62:0x005b, B:64:0x006b, B:65:0x00ed, B:67:0x00f3, B:69:0x010d, B:70:0x012e, B:68:0x010a, B:53:0x0025, B:55:0x002b, B:57:0x002f, B:58:0x0034), top: B:82:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.regularpowerup.RegularPowerUpSuggestedRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C136276a9 c136276a9 = (C136276a9) AbstractC272018e.A05(68078);
                        C271918d c271918dA00 = C271918d.A00(69459);
                        if (!C18N.A1X(AbstractC93744aC.A0L(c136276a9.A00), 36313531876056332L) || ((C208679vp) c271918dA00.get()).A00().isEmpty()) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = tv0.A01;
                            FbUserSession fbUserSession = tv0.A05;
                            TFW tfw = tv0.A09;
                            Function0 function0 = tv0.A0H;
                            EditText editText = tv0.A02;
                            C18Q.A0J(1, context, fbUserSession, tfw, function0);
                            RegularPowerUpSuggestedRow regularPowerUpSuggestedRow = new RegularPowerUpSuggestedRow();
                            regularPowerUpSuggestedRow.A01 = fbUserSession;
                            regularPowerUpSuggestedRow.A0A = tfw;
                            regularPowerUpSuggestedRow.A0C = function0;
                            regularPowerUpSuggestedRow.A00 = editText;
                            regularPowerUpSuggestedRow.A06 = AbstractC29061Hl.A02(fbUserSession, 115594);
                            regularPowerUpSuggestedRow.A05 = C27791Ba.A00(context, 69572);
                            regularPowerUpSuggestedRow.A04 = C273518x.A00(66918);
                            regularPowerUpSuggestedRow.A02 = C273318u.A00(68572);
                            regularPowerUpSuggestedRow.A03 = C273518x.A00(66287);
                            SuggestedRowTitleView suggestedRowTitleView = new SuggestedRowTitleView(context, null, 0);
                            suggestedRowTitleView.setText(context.getText(2132032852));
                            regularPowerUpSuggestedRow.A0B = suggestedRowTitleView;
                            LithoView lithoView = new LithoView(context);
                            regularPowerUpSuggestedRow.A07 = lithoView;
                            AbstractC272018e.A05(69458);
                            C208679vp c208679vp = (C208679vp) AbstractC272018e.A05(69459);
                            D3Z d3z = new D3Z(fbUserSession, C0RG.A00);
                            regularPowerUpSuggestedRow.A09 = d3z;
                            List<EnumC113145Sj> listA00 = c208679vp.A00();
                            ArrayList arrayListA1R = AnonymousClass177.A1R(listA00);
                            for (EnumC113145Sj enumC113145Sj : listA00) {
                                C24750yX.A0G(enumC113145Sj, 1);
                                C200949g7 c200949g7 = new C200949g7();
                                c200949g7.A00 = enumC113145Sj;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c200949g7);
                            }
                            C58974Tg1 c58974Tg1 = new C58974Tg1(regularPowerUpSuggestedRow);
                            d3z.A00 = lithoView;
                            d3z.A04 = arrayListA1R;
                            d3z.A02 = c58974Tg1;
                            D3Z.A00(d3z);
                            regularPowerUpSuggestedRow.A0B.setVisibility(8);
                            regularPowerUpSuggestedRow.A07.setVisibility(8);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tv0.A0E = regularPowerUpSuggestedRow;
                            obj = C1Y5.A02;
                        }
                        tv0.A0N = obj;
                    }
                } catch (Exception e) {
                    tv0.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0N != C1Y5.A03;
    }

    public static boolean A05(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = tv0.A01;
                        TFW tfw = tv0.A09;
                        EditText editText = tv0.A02;
                        FbUserSession fbUserSession = tv0.A05;
                        AbstractC165637oT.A11(1, context, tfw, fbUserSession);
                        StickerSearchSuggestionRow stickerSearchSuggestionRow = new StickerSearchSuggestionRow();
                        stickerSearchSuggestionRow.A02 = fbUserSession;
                        stickerSearchSuggestionRow.A03 = C273518x.A00(68452);
                        stickerSearchSuggestionRow.A00 = -1;
                        C59235Tke c59235Tke = new C59235Tke(tfw, stickerSearchSuggestionRow, 1);
                        stickerSearchSuggestionRow.A06 = c59235Tke;
                        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0772, (ViewGroup) null);
                        C24750yX.A0K(viewInflate, C18M.A00(4));
                        ViewStub viewStub = (ViewStub) viewInflate;
                        stickerSearchSuggestionRow.A01 = viewStub;
                        SuggestedRowTitleView suggestedRowTitleView = new SuggestedRowTitleView(context, null, 0);
                        suggestedRowTitleView.setText(context.getText(2132033731));
                        stickerSearchSuggestionRow.A05 = suggestedRowTitleView;
                        AbstractC272018e.A05(115601);
                        stickerSearchSuggestionRow.A07 = C41101JcA.A00(viewStub, editText, c59235Tke, null, EnumC39902Iwl.STICKER, null);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tv0.A0F = stickerSearchSuggestionRow;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    tv0.A0O = obj;
                } catch (Exception e) {
                    tv0.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d6 A[Catch: Exception -> 0x00ea, all -> 0x00f0, TryCatch #1 {Exception -> 0x00ea, blocks: (B:45:0x0016, B:47:0x001a, B:49:0x0020, B:57:0x003a, B:59:0x0055, B:63:0x00d9, B:64:0x00e1, B:65:0x00e7, B:62:0x00d6, B:50:0x0025, B:52:0x002b, B:54:0x002f, B:55:0x0034), top: B:77:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(TV0 tv0) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (tv0.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tv0.A08;
            String strA00 = AbstractC165597oP.A00(15);
            c1ye.A02("messaging.suggestedkeyboard.core.composer.rows.stickerhint.StickerHintSuggestedRow");
            try {
                try {
                    C4H2 c4h2 = tv0.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = tv0.A05;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC272018e.A05(67870);
                        if (C18N.A1X(C1CO.A03(), 72343522895800317L)) {
                            Context context = tv0.A01;
                            TFW tfw = tv0.A09;
                            Function0 function0 = tv0.A0H;
                            EditText editText = tv0.A02;
                            AbstractC93764aE.A0k(1, context, tfw, function0);
                            StickerHintSuggestedRow stickerHintSuggestedRow = new StickerHintSuggestedRow();
                            stickerHintSuggestedRow.A03 = fbUserSession;
                            stickerHintSuggestedRow.A0A = function0;
                            stickerHintSuggestedRow.A02 = editText;
                            stickerHintSuggestedRow.A04 = AbstractC29061Hl.A02(fbUserSession, 66725);
                            stickerHintSuggestedRow.A00 = -1;
                            C59235Tke c59235Tke = new C59235Tke(tfw, stickerHintSuggestedRow, 2);
                            stickerHintSuggestedRow.A08 = c59235Tke;
                            C59238Tkh c59238Tkh = new C59238Tkh(tfw, stickerHintSuggestedRow);
                            stickerHintSuggestedRow.A06 = c59238Tkh;
                            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0772, (ViewGroup) null);
                            C24750yX.A0K(viewInflate, C18M.A00(4));
                            ViewStub viewStub = (ViewStub) viewInflate;
                            stickerHintSuggestedRow.A01 = viewStub;
                            SuggestedRowTitleView suggestedRowTitleView = new SuggestedRowTitleView(context, null, 0);
                            suggestedRowTitleView.setText(context.getText(2132033444));
                            stickerHintSuggestedRow.A07 = suggestedRowTitleView;
                            AbstractC272018e.A05(115601);
                            C42018Jtu c42018JtuA00 = C41101JcA.A00(viewStub, editText, c59235Tke, c59238Tkh, EnumC39902Iwl.STICKER_SUGGESTIONS, null);
                            stickerHintSuggestedRow.A09 = c42018JtuA00;
                            c42018JtuA00.A0O = (List) ((StickerSuggestionsController) C273418w.A0D(stickerHintSuggestedRow.A04)).A01.A01;
                            c42018JtuA00.A0J = ImmutableList.m410of();
                            if (editText != null) {
                                editText.addTextChangedListener(new TXi(stickerHintSuggestedRow, 2));
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tv0.A0G = stickerHintSuggestedRow;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tv0.A0P = obj;
                    }
                } catch (Exception e) {
                    tv0.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tv0.A0P != C1Y5.A03;
    }
}
