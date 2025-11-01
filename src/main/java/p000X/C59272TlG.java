package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.TlG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59272TlG implements UAM {
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C146776t8 A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C137236bs A04;
    public final /* synthetic */ InterfaceC44593KzD A05;
    public final /* synthetic */ UAM A06;
    public final /* synthetic */ C167247rx A07;
    public final /* synthetic */ C7JH A08;

    public C59272TlG(View view, C146776t8 c146776t8, ThreadKey threadKey, C137236bs c137236bs, InterfaceC44593KzD interfaceC44593KzD, UAM uam, C167247rx c167247rx, C7JH c7jh, long j) {
        this.A05 = interfaceC44593KzD;
        this.A04 = c137236bs;
        this.A03 = threadKey;
        this.A08 = c7jh;
        this.A06 = uam;
        this.A02 = c146776t8;
        this.A07 = c167247rx;
        this.A01 = view;
        this.A00 = j;
    }

    @Override // p000X.UAM
    public void BPd() {
        InterfaceC44593KzD interfaceC44593KzD = this.A05;
        C137236bs c137236bs = this.A04;
        ThreadKey threadKey = this.A03;
        C7JH c7jh = this.A08;
        interfaceC44593KzD.BPc(threadKey, new C59270TlE(this.A01, this.A02, c137236bs, this.A07, c7jh, 0, this.A00), c7jh.A02);
        this.A06.BPd();
    }

    @Override // p000X.UAM
    public void BeZ() {
        InterfaceC44593KzD interfaceC44593KzD = this.A05;
        C137236bs c137236bs = this.A04;
        ThreadKey threadKey = this.A03;
        C7JH c7jh = this.A08;
        interfaceC44593KzD.BeY(threadKey, new C59270TlE(this.A01, this.A02, c137236bs, this.A07, c7jh, 1, this.A00), c7jh.A02);
        this.A06.BeZ();
    }

    @Override // p000X.UAM
    public void Bqq() {
        this.A06.Bqq();
    }
}
