package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rtc.expression.activities.effect.RtcEffectActivityBuilder;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.AAj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21153AAj implements InterfaceC21872Abr {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ EffectItem A02;
    public final /* synthetic */ RtcEffectActivityBuilder A03;
    public final /* synthetic */ SettableFuture A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public C21153AAj(FbUserSession fbUserSession, C273418w c273418w, EffectItem effectItem, RtcEffectActivityBuilder rtcEffectActivityBuilder, SettableFuture settableFuture, String str, String str2, String str3, String str4) {
        this.A02 = effectItem;
        this.A04 = settableFuture;
        this.A03 = rtcEffectActivityBuilder;
        this.A06 = str;
        this.A05 = str2;
        this.A07 = str3;
        this.A08 = str4;
        this.A00 = fbUserSession;
        this.A01 = c273418w;
    }
}
