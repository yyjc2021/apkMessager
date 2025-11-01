package p000X;

import com.facebook.pando.Summary;

/* renamed from: X.K7r, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42441K7r implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2376$t;
    public final Object A00;

    public C42441K7r(Object obj, int i) {
        this.f2376$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        boolean z;
        Summary summary;
        com.facebook.graphservice.interfaces.Summary graphServiceSummary;
        switch (this.f2376$t) {
            case 0:
                ((C4LW) this.A00).onSuccess(interfaceC50532OXf);
                break;
            case 1:
                if (interfaceC50532OXf != null) {
                    ((J66) this.A00).A06.D60(new K8L(interfaceC50532OXf, null));
                    break;
                }
                break;
            default:
                InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                interfaceC89424Fb.DGA(AbstractC41827JoK.A00(interfaceC50532OXf, C43659Kj3.A00));
                InterfaceC44249KtV interfaceC44249KtVBGv = interfaceC50532OXf.BGv();
                boolean z2 = false;
                if (interfaceC44249KtVBGv != null) {
                    z = interfaceC44249KtVBGv.isFinal();
                }
                if (!(interfaceC44249KtVBGv instanceof com.facebook.graphservice.interfaces.Summary) || (graphServiceSummary = (com.facebook.graphservice.interfaces.Summary) interfaceC44249KtVBGv) == null) {
                    if ((interfaceC44249KtVBGv instanceof Summary) && (summary = (Summary) interfaceC44249KtVBGv) != null) {
                        graphServiceSummary = summary.toGraphServiceSummary();
                        if (graphServiceSummary.isNetworkComplete) {
                            z2 = true;
                        }
                    }
                } else if (graphServiceSummary.isNetworkComplete) {
                }
                if (z || z2) {
                    interfaceC89424Fb.AGG(null);
                    break;
                }
                break;
        }
    }
}
