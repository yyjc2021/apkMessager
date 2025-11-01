package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* renamed from: X.RUi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54955RUi implements Runnable {
    public static final String __redex_internal_original_name = "IgluDynamicMediaGraph$updateEffect$1";
    public final /* synthetic */ P31 A00;
    public final /* synthetic */ MediaEffect A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC54955RUi(P31 p31, MediaEffect mediaEffect, String str, String str2) {
        this.A00 = p31;
        this.A01 = mediaEffect;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A05.A01(this.A01, this.A02, this.A03);
    }
}
