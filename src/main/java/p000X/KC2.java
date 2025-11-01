package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.messaging.photos.editing.photolayer.photopicker.PhotoPickerBottomSheetFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes8.dex */
public final class KC2 implements InterfaceC44615KzZ {
    public final /* synthetic */ PhotoPickerBottomSheetFragment A00;

    public KC2(PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment) {
        this.A00 = photoPickerBottomSheetFragment;
    }

    @Override // p000X.InterfaceC44615KzZ
    public void AHg(InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void BnC() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void Bss() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void Byr() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C48(Intent intent) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C6b() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C6c() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CAZ(MediaResource mediaResource) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public /* bridge */ /* synthetic */ void CEO(Boolean bool) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public /* bridge */ /* synthetic */ void CEP(Boolean bool) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CO8(MediaResource mediaResource, String str) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CTE() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CUe(C40821JTx c40821JTx, MediaResource mediaResource) {
        C24750yX.A0G(mediaResource, 0);
        PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment = this.A00;
        photoPickerBottomSheetFragment.A0z();
        C40646JMo c40646JMo = photoPickerBottomSheetFragment.A01;
        if (c40646JMo != null) {
            Uri uri = mediaResource.A0G;
            C42041JuR c42041JuR = c40646JMo.A00;
            ImmutableList immutableListA03 = c42041JuR.A0n.A03(PhotoLayer.class);
            if (!immutableListA03.isEmpty()) {
                C4GG it = immutableListA03.iterator();
                while (it.hasNext()) {
                    PhotoLayer photoLayer = (PhotoLayer) AbstractC36435HSq.A0w(it);
                    List list = photoLayer.A09;
                    list.add(uri);
                    photoLayer.A09 = list;
                    photoLayer.A06 = AbstractC22353AkE.A05(list, 1);
                    photoLayer.A08 = uri;
                    C41734Jmf.A00(photoLayer, EnumC39725Itu.A02);
                }
                return;
            }
            PhotoLayer photoLayer2 = new PhotoLayer();
            photoLayer2.A03(true);
            c42041JuR.A0n.A05(photoLayer2);
            int i = c42041JuR.A09;
            int i2 = c42041JuR.A08;
            float f = c42041JuR.A04;
            photoLayer2.A07 = i;
            photoLayer2.A04 = i2;
            photoLayer2.A08(f);
            float f2 = c42041JuR.A02;
            float f3 = c42041JuR.A01;
            float f4 = c42041JuR.A03;
            float f5 = c42041JuR.A00;
            photoLayer2.A02 = f2;
            photoLayer2.A01 = f3;
            photoLayer2.A03 = f4;
            photoLayer2.A00 = f5;
            photoLayer2.A05 = c42041JuR.A07;
            List list2 = photoLayer2.A09;
            list2.add(uri);
            photoLayer2.A09 = list2;
            photoLayer2.A06 = AbstractC22353AkE.A05(list2, 1);
            photoLayer2.A08 = uri;
            C41734Jmf.A00(photoLayer2, EnumC39725Itu.A02);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CZQ() {
    }
}
