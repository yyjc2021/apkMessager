package p000X;

import com.facebook.inspiration.model.InspirationFbShortsGallerySelectedMediasModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.QYo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53708QYo {
    public int A00;
    public int A01;
    public int A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableMap A06;
    public boolean A07;

    public C53708QYo(InspirationFbShortsGallerySelectedMediasModel inspirationFbShortsGallerySelectedMediasModel) {
        C2N6.A06(inspirationFbShortsGallerySelectedMediasModel);
        this.A03 = inspirationFbShortsGallerySelectedMediasModel.A03;
        this.A07 = inspirationFbShortsGallerySelectedMediasModel.A07;
        this.A00 = inspirationFbShortsGallerySelectedMediasModel.A00;
        this.A01 = inspirationFbShortsGallerySelectedMediasModel.A01;
        this.A02 = inspirationFbShortsGallerySelectedMediasModel.A02;
        this.A04 = inspirationFbShortsGallerySelectedMediasModel.A04;
        this.A05 = inspirationFbShortsGallerySelectedMediasModel.A05;
        this.A06 = inspirationFbShortsGallerySelectedMediasModel.A06;
    }

    public void A00(ImmutableList immutableList) {
        this.A04 = immutableList;
        C2N6.A07(immutableList, "selectedMediaData");
    }

    public C53708QYo() {
        this.A03 = ImmutableList.m410of();
        this.A00 = -1;
        this.A01 = -1;
        this.A04 = ImmutableList.m410of();
        this.A05 = ImmutableList.m410of();
        this.A06 = RegularImmutableMap.A03;
    }
}
