package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.nativetemplates.p080fb.screens.common.ScreenDataFetch;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FDv extends FEV {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ViewerContext A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    public FDv() {
        super("ScreenProps");
        this.A00 = 47251464;
    }

    public static FEO A01(Context context) {
        FDv fDv = new FDv();
        FEO feo = new FEO(context, fDv);
        feo.A03 = new String[]{"minifiedScreenStyle", "params", "path"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        feo.A02 = bitSetA1D;
        feo.A01 = fDv;
        feo.A00 = context;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return feo;
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(new Object[]{this.A05, this.A06, Integer.valueOf(this.A01), this.A07, Integer.valueOf(this.A02), this.A08, this.A09, this.A0A, this.A04});
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        String str = this.A05;
        if (str != null) {
            bundleA0G.putString("customStoryRenderLocation", str);
        }
        bundleA0G.putInt("customTTRCMarkerID", this.A00);
        String str2 = this.A06;
        if (str2 != null) {
            bundleA0G.putString("formData", str2);
        }
        bundleA0G.putInt("freshCacheTTLSeconds", this.A01);
        String str3 = this.A07;
        if (str3 != null) {
            bundleA0G.putString("graphqlRequestOverrideURL", str3);
        }
        bundleA0G.putInt("maxCacheTTLSeconds", this.A02);
        bundleA0G.putInt("minifiedScreenStyle", this.A03);
        String str4 = this.A08;
        if (str4 != null) {
            bundleA0G.putString("params", str4);
        }
        String str5 = this.A09;
        if (str5 != null) {
            bundleA0G.putString("path", str5);
        }
        String str6 = this.A0A;
        if (str6 != null) {
            bundleA0G.putString("stateData", str6);
        }
        ViewerContext viewerContext = this.A04;
        if (viewerContext != null) {
            bundleA0G.putParcelable("viewerContext", viewerContext);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return ScreenDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEO feoA01 = A01(context);
        feoA01.A01.A05 = bundle.getString("customStoryRenderLocation");
        feoA01.A01.A00 = bundle.getInt("customTTRCMarkerID");
        feoA01.A01.A06 = bundle.getString("formData");
        feoA01.A01.A01 = bundle.getInt("freshCacheTTLSeconds");
        feoA01.A01.A07 = bundle.getString("graphqlRequestOverrideURL");
        feoA01.A01.A02 = bundle.getInt("maxCacheTTLSeconds");
        feoA01.A01.A03 = bundle.getInt("minifiedScreenStyle");
        feoA01.A02.set(0);
        feoA01.A01.A08 = bundle.getString("params");
        feoA01.A02.set(1);
        feoA01.A01.A09 = bundle.getString("path");
        feoA01.A02.set(2);
        feoA01.A01.A0A = bundle.getString("stateData");
        if (bundle.containsKey("viewerContext")) {
            feoA01.A01.A04 = (ViewerContext) bundle.getParcelable("viewerContext");
        }
        return feoA01.A00();
    }

    @Override // p000X.C4N1
    public Map A08(Context context) {
        HashMap mapA0w = AnonymousClass001.A0w();
        String str = this.A09;
        int i = this.A00;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put("screen_path", str);
        AnonymousClass001.A1E(AbstractC93724aA.A00(485), mapA0w, i);
        mapA0w.put("ttrc_custom_annotations", mapA0w2);
        return mapA0w;
    }

    public boolean equals(Object obj) {
        FDv fDv;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (this != obj) {
            if (!(obj instanceof FDv) || (((str = this.A05) != (str2 = (fDv = (FDv) obj).A05) && (str == null || !str.equals(str2))) || this.A00 != fDv.A00 || (((str3 = this.A06) != (str4 = fDv.A06) && (str3 == null || !str3.equals(str4))) || this.A01 != fDv.A01 || (((str5 = this.A07) != (str6 = fDv.A07) && (str5 == null || !str5.equals(str6))) || this.A02 != fDv.A02 || this.A03 != fDv.A03 || ((str7 = this.A08) != (str8 = fDv.A08) && (str7 == null || !str7.equals(str8))))))) {
                return false;
            }
            String str9 = this.A09;
            String str10 = fDv.A09;
            if (str9 != str10 && (str9 == null || !str9.equals(str10))) {
                return false;
            }
            String str11 = this.A0A;
            String str12 = fDv.A0A;
            if (str11 != str12 && (str11 == null || !str11.equals(str12))) {
                return false;
            }
            ViewerContext viewerContext = this.A04;
            ViewerContext viewerContext2 = fDv.A04;
            if (viewerContext != viewerContext2 && (viewerContext == null || !viewerContext.equals(viewerContext2))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, Integer.valueOf(this.A00), this.A06, Integer.valueOf(this.A01), this.A07, Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A08, this.A09, this.A0A, this.A04});
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        String str = this.A05;
        if (str != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("customStoryRenderLocation", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str, sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("customTTRCMarkerID");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A00);
        String str2 = this.A06;
        if (str2 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("formData", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str2, sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("freshCacheTTLSeconds");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A01);
        String str3 = this.A07;
        if (str3 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("graphqlRequestOverrideURL", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str3, sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("maxCacheTTLSeconds");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A02);
        sbA1D.append(" ");
        sbA1D.append("minifiedScreenStyle");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A03);
        String str4 = this.A08;
        if (str4 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("params", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str4, sbA1D);
        }
        String str5 = this.A09;
        if (str5 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("path", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str5, sbA1D);
        }
        String str6 = this.A0A;
        if (str6 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("stateData", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str6, sbA1D);
        }
        ViewerContext viewerContext = this.A04;
        if (viewerContext != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(viewerContext, "viewerContext", sbA1D);
        }
        return sbA1D.toString();
    }
}
