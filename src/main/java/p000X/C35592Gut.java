package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;

/* renamed from: X.Gut */
/* loaded from: classes7.dex */
public final class C35592Gut implements UBW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C273418w A05;
    public final /* synthetic */ C273418w A06;

    public C35592Gut(Context context, Intent intent, C0X0 c0x0, C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C273418w c273418w4) {
        this.A02 = c0x0;
        this.A00 = context;
        this.A01 = intent;
        this.A06 = c273418w;
        this.A03 = c273418w2;
        this.A05 = c273418w3;
        this.A04 = c273418w4;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        if (!((C40331pT) C273418w.A0D(this.A06)).A03()) {
            C273418w.A0G(this.A03);
            GLY.A01(this.A00, this.A02);
        } else {
            try {
                ((C06I) C273418w.A0D(this.A05)).A01().A0B(this.A00, this.A01);
            } catch (ActivityNotFoundException e) {
                C273418w.A06(this.A04).softReport("BubblesSetting", AbstractC10760Rg.A0Z("ActivityNotFoundException from intent : ", this.A01.getAction()), e);
            }
        }
    }
}
