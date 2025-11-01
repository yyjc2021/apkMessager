package p000X;

import android.os.Build;
import android.text.StaticLayout;

/* renamed from: X.Tbx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58746Tbx implements U9H {
    @Override // p000X.U9H
    public StaticLayout AIo(C57221Sj7 c57221Sj7) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(c57221Sj7.A0E, 0, c57221Sj7.A03, c57221Sj7.A0C, c57221Sj7.A09);
        builderObtain.setTextDirection(c57221Sj7.A0B);
        builderObtain.setAlignment(c57221Sj7.A0A);
        builderObtain.setMaxLines(c57221Sj7.A08);
        builderObtain.setEllipsize(c57221Sj7.A0D);
        builderObtain.setEllipsizedWidth(c57221Sj7.A02);
        builderObtain.setLineSpacing(0.0f, c57221Sj7.A00);
        builderObtain.setIncludePad(c57221Sj7.A0F);
        builderObtain.setBreakStrategy(c57221Sj7.A01);
        builderObtain.setHyphenationFrequency(c57221Sj7.A04);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(c57221Sj7.A05);
        builderObtain.setUseLineSpacingFromFallbacks(c57221Sj7.A0G);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            AbstractC58468THn.A00(builderObtain, c57221Sj7.A06, c57221Sj7.A07);
            if (i >= 35) {
                AbstractC57424Sn3.A00(builderObtain);
            }
        }
        return builderObtain.build();
    }

    @Override // p000X.U9H
    public boolean BXR(StaticLayout staticLayout, boolean z) {
        return Build.VERSION.SDK_INT >= 33 ? AbstractC58468THn.A01(staticLayout) : z;
    }
}
