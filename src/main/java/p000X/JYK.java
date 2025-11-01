package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import java.io.InputStream;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class JYK {
    public InputStream A00;
    public String A01;
    public String A02;
    public String A03;
    public final C0M4 A07 = C271918d.A00(138);
    public final Context A06 = FbInjector.A00();
    public final C0M4 A08 = C271818c.A00(65574);
    public final C0M4 A09 = C271918d.A00(148109);
    public Integer A05 = null;
    public boolean A04 = false;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C55J A00() {
        boolean z;
        AnonymousClass066.A01(this.A03, "projectName not set");
        if (this.A05 == null && this.A02 == null) {
            z = false;
            if (this.A00 != null) {
            }
        } else {
            z = true;
        }
        AnonymousClass066.A06(z, "One of assetUri/assetResourceId/assetStream must be set");
        String str = this.A02;
        if (str == null || C55L.A00(str)) {
            AnonymousClass066.A01(this.A01, "assetName not set");
        }
        if (C55L.A00(this.A02)) {
            this.A04 = false;
        }
        C4MP c4mpA0W = AbstractC36436HSr.A0W(this.A07);
        String str2 = this.A03;
        String str3 = this.A01;
        String str4 = this.A02;
        Integer num = this.A05;
        InputStream inputStream = this.A00;
        boolean z2 = this.A04;
        AbstractC272018e.A0F(c4mpA0W);
        try {
            return new C55J(inputStream, num, str2, str3, str4, z2);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public void A01(int i) throws Resources.NotFoundException {
        C0M4 c0m4 = this.A08;
        String resourceTypeName = ((Resources) c0m4.get()).getResourceTypeName(i);
        if (!resourceTypeName.startsWith("drawable")) {
            if (!resourceTypeName.startsWith("raw")) {
                throw AnonymousClass001.A0q(String.format(Locale.US, "Unsupported Resource Type: %s (for: 0x%08X)", AnonymousClass001.A1a(resourceTypeName, i)));
            }
            this.A05 = Integer.valueOf(i);
            return;
        }
        this.A09.get();
        Resources resources = (Resources) c0m4.get();
        Resources.Theme theme = this.A06.getTheme();
        C24750yX.A0G(resources, 0);
        Object objA01 = AbstractC125515vV.A01(resources.getDrawable(i, theme));
        if (objA01 instanceof AbstractC45871zv) {
            objA01 = ((AbstractC45871zv) objA01).A00;
        }
        if (!(objA01 instanceof InterfaceC90824Ls)) {
            throw AnonymousClass001.A0q(String.format(Locale.US, "Unsupported Drawable Type for: 0x%08X", AnonymousClass001.A1Z(i)));
        }
        String str = ((AnonymousClass486) ((InterfaceC90824Ls) objA01)).A00.A02.A02;
        this.A02 = str;
        if (str == null) {
            throw AnonymousClass001.A0q(String.format(Locale.US, "Unable to extract URI for: 0x%08X", AnonymousClass001.A1Z(i)));
        }
    }
}
