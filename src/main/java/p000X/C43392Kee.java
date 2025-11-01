package p000X;

import java.io.File;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kee, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43392Kee extends C0RQ implements Function0 {
    public final /* synthetic */ IllegalArgumentException $exception;
    public final /* synthetic */ int $imageHeight;
    public final /* synthetic */ int $imageWidth;
    public final /* synthetic */ String $path;
    public final /* synthetic */ int $targetContainerHeight;
    public final /* synthetic */ int $targetContainerWidth;
    public final /* synthetic */ C70403Kv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43392Kee(C70403Kv c70403Kv, IllegalArgumentException illegalArgumentException, String str, int i, int i2, int i3, int i4) {
        super(0);
        this.this$0 = c70403Kv;
        this.$exception = illegalArgumentException;
        this.$path = str;
        this.$imageWidth = i;
        this.$imageHeight = i2;
        this.$targetContainerWidth = i3;
        this.$targetContainerHeight = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC09250Jq interfaceC09250JqACl = this.this$0.A00.ACl("decode_file_error", 794504198);
        IllegalArgumentException illegalArgumentException = this.$exception;
        if (illegalArgumentException != null) {
            interfaceC09250JqACl.CxF(illegalArgumentException);
        }
        String str = this.$path;
        if (str != null) {
            interfaceC09250JqACl.A8c("input_path", str);
            File fileA0G = AnonymousClass001.A0G(this.$path);
            interfaceC09250JqACl.A8d("file_exists", fileA0G.exists());
            interfaceC09250JqACl.A8b(AbstractC76793hO.A00(35), fileA0G.length());
        }
        interfaceC09250JqACl.A8a("image_width", this.$imageWidth);
        interfaceC09250JqACl.A8a("image_height", this.$imageHeight);
        interfaceC09250JqACl.A8a("target_container_width", this.$targetContainerWidth);
        interfaceC09250JqACl.A8a("target_container_height", this.$targetContainerHeight);
        interfaceC09250JqACl.report();
        return C0Es.A00;
    }
}
