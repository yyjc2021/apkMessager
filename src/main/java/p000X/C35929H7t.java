package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.H7t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35929H7t implements InterfaceC878647k {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C117455fa A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ boolean A04;

    public C35929H7t(C117455fa c117455fa, MediaResource mediaResource, long j, long j2, boolean z) {
        this.A02 = c117455fa;
        this.A03 = mediaResource;
        this.A01 = j;
        this.A04 = z;
        this.A00 = j2;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        EnumC39795Iv2 enumC39795Iv2 = EnumC39795Iv2.A05;
        C117455fa c117455fa = this.A02;
        if (obj == enumC39795Iv2) {
            GDM gdmA02 = C117455fa.A02(c117455fa);
            String str = this.A03.A10;
            C273418w.A0C(gdmA02.A01).markerPoint(481247024, C18P.A06(str), "media_cache_hit");
            gdmA02.A00(str);
            return C1FJ.A01;
        }
        C117255fF c117255fF = (C117255fF) C273418w.A0D(c117455fa.A08);
        MediaResource mediaResource = this.A03;
        c117255fF.A02(mediaResource, false);
        return C117455fa.A03(c117455fa.A01, c117455fa, mediaResource, this.A01, this.A00, this.A04);
    }
}
