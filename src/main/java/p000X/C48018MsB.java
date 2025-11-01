package p000X;

import com.facebook.facecast.display.debugoverlay.FacecastDebugCategoryView;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.MsB */
/* loaded from: classes9.dex */
public final class C48018MsB {
    public final FbTextView A00;
    public final Runnable A01;
    public final /* synthetic */ FacecastDebugCategoryView A02;

    public C48018MsB(FacecastDebugCategoryView facecastDebugCategoryView, FbTextView fbTextView) {
        this.A02 = facecastDebugCategoryView;
        this.A00 = fbTextView;
        this.A01 = new OB5(this, facecastDebugCategoryView);
    }
}
