package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZU {
    public C36924Hfa A00;
    public BloksComponentQueryResources A01;
    public String A02;
    public String A03;
    public Map A04;
    public Map A05 = null;

    public JZU(C36924Hfa c36924Hfa, BloksComponentQueryResources bloksComponentQueryResources, String str, String str2, Map map) {
        this.A00 = c36924Hfa;
        this.A02 = str;
        this.A04 = map;
        this.A03 = str2;
        this.A01 = bloksComponentQueryResources;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZU) {
                JZU jzu = (JZU) obj;
                if (!C24750yX.areEqual(this.A00, jzu.A00) || !C24750yX.areEqual(this.A02, jzu.A02) || !C24750yX.areEqual(this.A04, jzu.A04) || !C24750yX.areEqual(this.A05, jzu.A05) || !C24750yX.areEqual(this.A03, jzu.A03) || !C24750yX.areEqual(this.A01, jzu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, (AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A02, C18N.A06(this.A00))) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksBatchedComponentQueryParseResult(componentParseResult=");
        sbA0k.append(this.A00);
        sbA0k.append(", appId=");
        sbA0k.append(this.A02);
        sbA0k.append(", consumedParams=");
        sbA0k.append(this.A04);
        sbA0k.append(", serverParams=");
        sbA0k.append(this.A05);
        sbA0k.append(", rawComponentPayload=");
        sbA0k.append(this.A03);
        sbA0k.append(", resources=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
