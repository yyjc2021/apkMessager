package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;

/* renamed from: X.8SS */
/* loaded from: classes5.dex */
public final class C8SS {
    public AudioModule A00;
    public CallManagerCallClient A01;
    public SignalingTransportProxy A02;
    public String A03;
    public String A04;
    public C0K4 A05;
    public C0K4 A06;
    public final C1Ae A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C0K4 A0C;
    public final Context A0D;

    public C8SS(C1Ae c1Ae) {
        this.A07 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0A = C273318u.A03(interfaceC76673fl, 67483);
        this.A06 = AnonymousClass016.A01(C8ST.A00);
        this.A08 = C273318u.A03(interfaceC76673fl, 68204);
        this.A0D = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0B = C273518x.A00(68522);
        this.A09 = C273518x.A00(16413);
        this.A05 = AnonymousClass016.A01(C8SU.A00);
        this.A0C = AnonymousClass016.A01(new C186638qM(this, 3));
    }
}
