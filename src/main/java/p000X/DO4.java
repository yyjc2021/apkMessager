package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DO4 implements InterfaceC44615KzZ {
    public final /* synthetic */ BtV A00;
    public final /* synthetic */ Set A01;

    public DO4(BtV btV, Set set) {
        this.A01 = set;
        this.A00 = btV;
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
        if (mediaResource != null) {
            String strValueOf = String.valueOf(mediaResource.A09);
            Uri uri = mediaResource.A0F;
            String path = uri != null ? uri.getPath() : null;
            Uri uri2 = mediaResource.A0G;
            int iOrdinal = mediaResource.A0R.ordinal();
            JZV jzv = new JZV(uri2, iOrdinal != 0 ? iOrdinal != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00, Integer.valueOf(mediaResource.A04), Integer.valueOf(mediaResource.A00), strValueOf, path);
            Set set = this.A01;
            if (set.contains(jzv)) {
                set.remove(jzv);
            } else if (set.size() < this.A00.A00) {
                set.add(jzv);
            }
            this.A00.A04.invoke(AbstractC12100Xa.A0m(set));
        }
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
        String strValueOf = String.valueOf(mediaResource.A09);
        Uri uri = mediaResource.A0F;
        String path = uri != null ? uri.getPath() : null;
        Uri uri2 = mediaResource.A0G;
        int iOrdinal = mediaResource.A0R.ordinal();
        JZV jzv = new JZV(uri2, iOrdinal != 0 ? iOrdinal != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00, Integer.valueOf(mediaResource.A04), Integer.valueOf(mediaResource.A00), strValueOf, path);
        Set set = this.A01;
        set.add(jzv);
        this.A00.A04.invoke(AbstractC12100Xa.A0m(set));
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CZQ() {
    }
}
