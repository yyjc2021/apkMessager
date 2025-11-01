package p000X;

import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceDataSource;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes10.dex */
public final class R3L implements GalleryPickerServiceDataSource {
    public InterfaceC22089AfW A00;
    public List A01;

    public R3L() {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A01 = immutableListM410of;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceDataSource
    public synchronized List getContent() {
        return this.A01;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceDataSource
    public void setGalleryPickerServiceListener(InterfaceC22089AfW interfaceC22089AfW) {
        this.A00 = interfaceC22089AfW;
    }
}
