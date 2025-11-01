package p000X;

import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hxy */
/* loaded from: classes8.dex */
public final class C37816Hxy extends C45I {
    public final String A00;
    public final boolean A01;
    public final /* synthetic */ GeneratedStickerSearchFragment A02;

    public C37816Hxy(GeneratedStickerSearchFragment generatedStickerSearchFragment, String str, boolean z) {
        this.A02 = generatedStickerSearchFragment;
        this.A00 = str;
        this.A01 = z;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        BTP btp = (BTP) obj;
        C24750yX.A0G(btp, 0);
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A02;
        GeneratedStickerSearchFragment.A0B(generatedStickerSearchFragment);
        String str = this.A00;
        generatedStickerSearchFragment.A0J = str;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(generatedStickerSearchFragment.A0B != null ? StickerGridView.A00((ImmutableList) btp.A01, (Integer) null) : null);
        boolean z = this.A01;
        GeneratedStickerSearchFragment.A0B(generatedStickerSearchFragment);
        if (C24750yX.areEqual(str, generatedStickerSearchFragment.A0J) && z) {
            builder.addAll(generatedStickerSearchFragment.A0F);
        }
        ImmutableList immutableListBuild = builder.build();
        generatedStickerSearchFragment.A0F = immutableListBuild;
        if (immutableListBuild.isEmpty()) {
            CharSequence text = btp.A02;
            if (text == null) {
                text = generatedStickerSearchFragment.getText(2132023152);
            }
            C24750yX.A0F(text);
            GeneratedStickerSearchFragment.A0C(generatedStickerSearchFragment, text);
        } else {
            StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
            if (stickerGridView != null) {
                stickerGridView.A0e(null, immutableListBuild, null, str, true);
            }
            C273418w.A07(generatedStickerSearchFragment.A0O).A08(new KT0(generatedStickerSearchFragment), 100L);
            GeneratedStickerSearchFragment.A0D(generatedStickerSearchFragment, C0RG.A0C);
        }
        GeneratedStickerSearchFragment.A0B(generatedStickerSearchFragment);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A02;
        CharSequence text = generatedStickerSearchFragment.getText(2132023152);
        C24750yX.A0C(text);
        GeneratedStickerSearchFragment.A0C(generatedStickerSearchFragment, text);
        GeneratedStickerSearchFragment.A0B(generatedStickerSearchFragment);
    }
}
