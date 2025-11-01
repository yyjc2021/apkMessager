package p000X;

import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kdl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43341Kdl extends AnonymousClass110 implements Function0 {

    /* renamed from: $t */
    public final int f2531$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C43341Kdl(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2531$t = i;
        switch (i) {
            case 0:
                cls = C23065AwW.class;
                str = "startDonutFlipAnimation(J)V";
                i3 = 0;
                str2 = "startDonutFlipAnimation";
                i2 = i3;
                break;
            case 1:
                cls = C36894Hf4.class;
                str = "removeFocusAndHideKeyboard()Z";
                i2 = 8;
                i3 = 0;
                str2 = "removeFocusAndHideKeyboard";
                break;
            case 2:
                cls = C39629IsJ.class;
                str = "closeContainer(Lkotlin/jvm/functions/Function0;)V";
                i3 = 0;
                str2 = "closeContainer";
                i2 = i3;
                break;
            default:
                cls = ImagineVideoViewModel.class;
                str = "uploadVideo(Ljava/io/File;)V";
                i3 = 0;
                str2 = "uploadVideo";
                i2 = i3;
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2531$t) {
            case 0:
                C23065AwW.A04((C23065AwW) this.receiver, 0L);
                break;
            case 1:
                ((C36894Hf4) this.receiver).A03();
                break;
            case 2:
                C39629IsJ.A01((C39629IsJ) this.receiver, null);
                break;
            default:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.receiver;
                ImagineVideoViewModel.A0D(imagineVideoViewModel, imagineVideoViewModel.A02);
                break;
        }
        return C0Es.A00;
    }
}
