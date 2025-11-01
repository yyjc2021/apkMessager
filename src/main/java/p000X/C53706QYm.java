package p000X;

import com.facebook.ipc.composer.model.InlineMediaPickerState;
import com.google.common.collect.ImmutableList;

/* renamed from: X.QYm */
/* loaded from: classes10.dex */
public final class C53706QYm {
    public int A00;
    public int A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;

    public C53706QYm(InterfaceC56042Ruq interfaceC56042Ruq) {
        C2N6.A06(interfaceC56042Ruq);
        boolean z = interfaceC56042Ruq instanceof InlineMediaPickerState;
        InlineMediaPickerState inlineMediaPickerState = (InlineMediaPickerState) interfaceC56042Ruq;
        if (z) {
            this.A04 = inlineMediaPickerState.A04;
            this.A05 = inlineMediaPickerState.A05;
            this.A02 = inlineMediaPickerState.A02;
            this.A00 = inlineMediaPickerState.A00;
            this.A01 = inlineMediaPickerState.A01;
            this.A03 = inlineMediaPickerState.A03;
            return;
        }
        String str = inlineMediaPickerState.A04;
        this.A04 = str;
        C2N6.A07(str, "folder");
        String str2 = inlineMediaPickerState.A05;
        this.A05 = str2;
        C2N6.A07(str2, "folderBucketId");
        ImmutableList immutableList = inlineMediaPickerState.A02;
        this.A02 = immutableList;
        C2N6.A07(immutableList, "folderIds");
        this.A00 = inlineMediaPickerState.A00;
        this.A01 = inlineMediaPickerState.A01;
        A00(inlineMediaPickerState.A03);
    }

    public void A00(ImmutableList immutableList) {
        this.A03 = immutableList;
        C2N6.A07(immutableList, "selectedMedias");
    }

    public C53706QYm() {
        this.A04 = "";
        this.A05 = "";
        this.A02 = ImmutableList.m410of();
        this.A00 = -1;
        this.A03 = ImmutableList.m410of();
    }
}
