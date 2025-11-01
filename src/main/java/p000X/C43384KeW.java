package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.KeW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43384KeW extends C0RQ implements Function0 {
    public final /* synthetic */ int $encodeQuality;
    public final /* synthetic */ int $imageHeight;
    public final /* synthetic */ int $imageWidth;
    public final /* synthetic */ boolean $isHD;
    public final /* synthetic */ int $outputBufferSize;
    public final /* synthetic */ C70403Kv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43384KeW(C70403Kv c70403Kv, int i, int i2, int i3, int i4, boolean z) {
        super(0);
        this.this$0 = c70403Kv;
        this.$encodeQuality = i;
        this.$isHD = z;
        this.$imageWidth = i2;
        this.$imageHeight = i3;
        this.$outputBufferSize = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC09250Jq interfaceC09250JqACl = this.this$0.A00.ACl("compress_bitmap_error", 794504198);
        interfaceC09250JqACl.A8a("encode_quality", this.$encodeQuality);
        interfaceC09250JqACl.A8d("is_hd_image", this.$isHD);
        interfaceC09250JqACl.A8a("image_width", this.$imageWidth);
        interfaceC09250JqACl.A8a("image_height", this.$imageHeight);
        interfaceC09250JqACl.A8a("output_buffer_size", this.$outputBufferSize);
        interfaceC09250JqACl.report();
        return C0Es.A00;
    }
}
