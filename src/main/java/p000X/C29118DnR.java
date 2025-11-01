package p000X;

import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29118DnR extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1492$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29118DnR(Object obj, Object obj2, String str, String str2, String str3, int i) {
        super(0);
        this.f1492$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A00 = obj2;
        this.A04 = str2;
        this.A02 = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f1492$t != 0) {
            ImagineVideoViewModel.A06((C40343JAm) this.A00, (ImagineVideoViewModel) this.A01, this.A03, this.A04, this.A02);
        } else {
            AiBotCreationViewModel aiBotCreationViewModel = ((C0C) this.A01).A0A;
            if (aiBotCreationViewModel != null) {
                AiBotCreationViewModel.A0E(aiBotCreationViewModel, null, this.A03, this.A04, this.A02, (List) this.A00, null, false);
            }
        }
        return C0Es.A00;
    }
}
