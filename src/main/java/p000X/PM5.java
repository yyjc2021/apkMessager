package p000X;

import android.content.Context;
import android.util.LruCache;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PM5 extends C55504RjV {
    public final Context A00;
    public final HeroPlayerSetting A01;

    public PM5(Context context, HeroPlayerSetting heroPlayerSetting, String str, boolean z) {
        C115225bT c115225bT = heroPlayerSetting.mLowLatencySetting;
        boolean z2 = c115225bT != null ? c115225bT.mUseAllPredictive : false;
        boolean z3 = heroPlayerSetting.allowOutOfBoundsAccessForPDash;
        boolean z4 = heroPlayerSetting.parseManifestIdentifier;
        boolean z5 = heroPlayerSetting.enableDashManifestPool;
        int i = heroPlayerSetting.dashManifestPoolSize;
        super.A01 = null;
        super.A00 = 0L;
        this.A07 = z2;
        this.A05 = z3;
        this.A03 = str == null ? StrictModeDI.empty : str;
        this.A06 = z4;
        if (z5 && !z) {
            C52419Pn0 c52419Pn0 = C52419Pn0.A01;
            if (c52419Pn0 == null) {
                synchronized (C52419Pn0.class) {
                    c52419Pn0 = C52419Pn0.A01;
                    if (c52419Pn0 == null) {
                        c52419Pn0 = new C52419Pn0();
                        c52419Pn0.A00 = new LruCache(i <= 0 ? 5 : i);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C52419Pn0.A01 = c52419Pn0;
                    }
                }
            }
            super.A01 = c52419Pn0;
        }
        try {
            this.A04 = XmlPullParserFactory.newInstance();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = heroPlayerSetting;
            this.A00 = context;
        } catch (XmlPullParserException e) {
            throw C18N.A0r("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x00fa  */
    @Override // p000X.C55504RjV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PME A0O(PME pme, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException, NumberFormatException {
        long j = -1;
        long jA0C = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A00;
        String attributeValue = xmlPullParser.getAttributeValue(null, "FBFirstSegmentRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            jA0C = strArrSplit.length == 2 ? C18N.A0C(strArrSplit, 1) : -1L;
        }
        long jA0C2 = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A05;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "FBSecondSegmentRange");
        if (attributeValue2 != null) {
            String[] strArrSplit2 = attributeValue2.split("-");
            jA0C2 = strArrSplit2.length == 2 ? C18N.A0C(strArrSplit2, 1) : -1L;
        }
        long jA0C3 = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A06;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "FBThirdSegmentRange");
        if (attributeValue3 != null) {
            String[] strArrSplit3 = attributeValue3.split("-");
            jA0C3 = strArrSplit3.length == 2 ? C18N.A0C(strArrSplit3, 1) : -1L;
        }
        long jA0C4 = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A06;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "FBFourthSegmentRange");
        if (attributeValue4 != null) {
            String[] strArrSplit4 = attributeValue4.split("-");
            jA0C4 = strArrSplit4.length == 2 ? C18N.A0C(strArrSplit4, 1) : -1L;
        }
        long jA0C5 = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A04;
        String attributeValue5 = xmlPullParser.getAttributeValue(null, "FBPrefetchSegmentRange");
        if (attributeValue5 != null) {
            String[] strArrSplit5 = attributeValue5.split("-");
            jA0C5 = strArrSplit5.length == 2 ? C18N.A0C(strArrSplit5, 1) : -1L;
        }
        long jA0C6 = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A02;
        String attributeValue6 = xmlPullParser.getAttributeValue(null, "FBMinimumPrefetchRange");
        if (attributeValue6 != null) {
            String[] strArrSplit6 = attributeValue6.split("-");
            if (strArrSplit6 != null) {
                try {
                    jA0C6 = strArrSplit6.length > 1 ? C18N.A0C(strArrSplit6, 1) : -1L;
                } catch (NumberFormatException unused) {
                    jA0C6 = -1;
                }
            }
        }
        long j2 = (pme == null || !(pme instanceof PMC)) ? -1L : ((PMC) pme).A03;
        String attributeValue7 = xmlPullParser.getAttributeValue(null, "FBPartialPrefetchRange");
        if (attributeValue7 != null) {
            String[] strArrSplit7 = attributeValue7.split("-");
            if (strArrSplit7 != null) {
                try {
                    if (strArrSplit7.length > 1) {
                        j = Long.parseLong(strArrSplit7[1]);
                    }
                } catch (NumberFormatException unused2) {
                }
            }
        } else {
            j = j2;
        }
        PME pmeA0O = super.A0O(pme, xmlPullParser);
        PMC pmc = new PMC(pmeA0O.A02, ((AbstractC52556PpP) pmeA0O).A01, ((AbstractC52556PpP) pmeA0O).A00, pmeA0O.A01, pmeA0O.A00);
        pmc.A00 = jA0C;
        pmc.A05 = jA0C2;
        pmc.A06 = jA0C3;
        pmc.A01 = jA0C4;
        pmc.A04 = jA0C5;
        pmc.A02 = jA0C6;
        pmc.A03 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pmc;
    }

    public PM5() {
        C115265bY c115265bY = new C115265bY();
        c115265bY.A0G = 0;
        c115265bY.A4S = false;
        c115265bY.A4I = true;
        this(null, new HeroPlayerSetting(c115265bY), null, false);
    }
}
