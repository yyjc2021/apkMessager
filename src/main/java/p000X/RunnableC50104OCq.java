package p000X;

import org.json.JSONObject;

/* renamed from: X.OCq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50104OCq implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaUploader$1$1$4";
    public final /* synthetic */ C49342NmS A00;
    public final /* synthetic */ JSONObject A01;

    public RunnableC50104OCq(C49342NmS c49342NmS, JSONObject jSONObject) {
        this.A00 = c49342NmS;
        this.A01 = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        OG3 og3 = (OG3) this.A00.A00;
        InterfaceC44543KyP interfaceC44543KyP = og3.A04;
        AbstractC36680HbT.A00(og3.A00, AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), AbstractC38221l5.A00(this.A01)), interfaceC44543KyP);
    }
}
