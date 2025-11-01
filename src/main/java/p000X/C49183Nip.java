package p000X;

/* renamed from: X.Nip, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49183Nip implements OW9 {
    public final /* synthetic */ OW9 A00;
    public final /* synthetic */ String A01;

    public C49183Nip(OW9 ow9, String str) {
        this.A01 = str;
        this.A00 = ow9;
    }

    @Override // p000X.OW9
    public void C4f(Throwable th, boolean z) {
        this.A00.C4f(th, z);
    }

    @Override // p000X.OW9
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if ("pytorch".equals(this.A01)) {
            try {
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
                C20050pB.loadLibrary("pytorch_jni_lite", 16);
                C20050pB.loadLibrary("aten_vulkan", 16);
            } catch (Throwable th) {
                C18960nH.A0J("FbVoltronModuleLoader", AbstractC165597oP.A00(70), th);
                this.A00.C4f(th, false);
                return;
            }
        }
        this.A00.onSuccess(obj);
    }
}
