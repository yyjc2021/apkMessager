package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class DHX implements CallerContextable {
    public static final CallerContext A0C = CallerContext.A08(DHX.class, "creative_editing_in_composer");
    public static final HashSet A0D;
    public static final List A0E;
    public static final String __redex_internal_original_name = "FrameAssetsLoader";
    public AbstractC16970jQ A00;
    public final C273418w A06 = C273518x.A00(32785);
    public final C273418w A0A = AbstractC165607oQ.A0K();
    public final C273418w A05 = C273518x.A00(16397);
    public final C273418w A09 = AbstractC93734aB.A0W();
    public final Context A01 = FbInjector.A00();
    public final C273418w A07 = C273518x.A00(32821);
    public final C273418w A04 = C273518x.A00(99493);
    public final C273418w A08 = C273518x.A00(67301);
    public final C273418w A03 = C273518x.A00(83250);
    public final C273418w A02 = C273518x.A00(131136);
    public final C1Ed A0B = C1CO.A06();

    static {
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) 1, (Object) 2);
        C24750yX.A0C(immutableListM412of);
        A0E = immutableListM412of;
        A0D = AnonymousClass001.A0x();
    }

    public static final File A00(DHX dhx) {
        AbstractC16970jQ abstractC16970jQ = dhx.A00;
        if (abstractC16970jQ != null) {
            return AnonymousClass001.A0G(abstractC16970jQ.A00());
        }
        try {
            File fileA0G = AnonymousClass001.A0G(((C46H) C273418w.A0D(dhx.A02)).AZS(205988221).getCanonicalPath());
            if (fileA0G.isDirectory()) {
                String path = fileA0G.getPath();
                C24750yX.A0C(path);
                dhx.A00 = new C25821CEj(path);
                return fileA0G;
            }
            InterfaceC09250Jq interfaceC09250JqA04 = ((C51155Ol7) C273418w.A0D(dhx.A04)).A04("null_text_asset_directory", __redex_internal_original_name, null, null);
            if (interfaceC09250JqA04 != null) {
                interfaceC09250JqA04.report();
            }
            return null;
        } catch (IOException e) {
            InterfaceC09250Jq interfaceC09250JqA042 = ((C51155Ol7) C273418w.A0D(dhx.A04)).A04("error_text_asset_directory", __redex_internal_original_name, null, null);
            if (interfaceC09250JqA042 == null) {
                return null;
            }
            interfaceC09250JqA042.CxF(e);
            interfaceC09250JqA042.report();
            return null;
        }
    }

    public final C09370Kj A01(FbUserSession fbUserSession, C58462jc c58462jc, int i) {
        ImmutableList immutableListA0b;
        HT4 ht4;
        HT4 ht4A0N;
        C24750yX.A0I(fbUserSession, c58462jc);
        File fileA00 = A00(this);
        if (fileA00 != null && this.A00 != null) {
            HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -1777944483, -1469394733);
            String strA0t = (ht4A0J == null || (immutableListA0b = ht4A0J.A0b(-1857425737, C58462jc.class)) == null || (ht4 = (HT4) AbstractC12100Xa.A0V(immutableListA0b)) == null || (ht4A0N = AbstractC22353AkE.A0N(ht4, C58462jc.class, 1866859064)) == null) ? null : ht4A0N.A0t(-1540063109);
            if (strA0t == null) {
                strA0t = "";
            }
            String strA01 = AbstractC22352AkD.A0y("\\.").A01(AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A01(AbstractC22352AkD.A0y(" ").A01(strA0t, ""), ""), "");
            String strA0t2 = c58462jc.A0t(-1318083737);
            String strA012 = strA0t2 != null ? AbstractC22352AkD.A0y("\\.").A01(AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A01(AbstractC22352AkD.A0y(" ").A01(strA0t2, ""), ""), "") : "";
            AbstractC16970jQ abstractC16970jQ = this.A00;
            if (abstractC16970jQ != null) {
                C0MD c0md = new C0MD();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(c58462jc.A0m());
                sbA0k.append('_');
                sbA0k.append(strA012);
                sbA0k.append(strA01.length() != 0 ? AbstractC10760Rg.A0N(strA01, '_') : "");
                sbA0k.append('_');
                sbA0k.append(c58462jc.A0t(-2115337775));
                sbA0k.append('_');
                sbA0k.append(i);
                C0MD.A07(abstractC16970jQ, c0md, fileA00, AnonymousClass001.A0e(".png", sbA0k));
                c0md.A0D(AbstractC93754aD.A0K());
                if (this.A0B.Ac4(18309445583459060L)) {
                    c0md.A0C(this.A01, "image/");
                }
                return c0md.A0A();
            }
        }
        return null;
    }
}
