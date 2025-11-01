package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DKU implements EAT {
    public final /* synthetic */ CET A00;

    public DKU(CET cet) {
        this.A00 = cet;
    }

    @Override // p000X.EAT
    public void BxJ() {
        Function0 function0 = this.A00.A05;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.EAT
    public void C6b() {
        Function0 function0 = this.A00.A06;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.EAT
    public void C6c() {
        Function0 function0 = this.A00.A07;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.EAT
    public void CTB(MediaResource mediaResource) {
        Function1 function1 = this.A00.A08;
        if (function1 != null) {
            function1.invoke(mediaResource);
        }
    }
}
