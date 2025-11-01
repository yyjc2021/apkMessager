package com.facebook.rtc.logging.api;

import java.util.Date;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC059703u;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C17890lF;
import p000X.C24750yX;
import p000X.C4N0;
import p000X.C78343kV;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.rtc.logging.api.RtcAppLog$log$1", m489f = "RtcAppLog.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RtcAppLog$log$1 extends C0NU implements Function2 {
    public final /* synthetic */ Date $date;
    public final /* synthetic */ String $level;
    public final /* synthetic */ String $msg;

    /* renamed from: $t */
    public final /* synthetic */ Throwable f3821$t;
    public final /* synthetic */ String $tag;
    public int label;
    public final /* synthetic */ C78343kV this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcAppLog$log$1(C78343kV c78343kV, String str, String str2, String str3, Throwable th, Date date, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c78343kV;
        this.$level = str;
        this.f3821$t = th;
        this.$tag = str2;
        this.$msg = str3;
        this.$date = date;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new RtcAppLog$log$1(this.this$0, this.$level, this.$tag, this.$msg, this.f3821$t, this.$date, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((RtcAppLog$log$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        String str;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        C4N0 c4n0 = (C4N0) this.this$0.A00.A00.get();
        String str2 = this.$level;
        Throwable th = this.f3821$t;
        String str3 = this.$tag;
        String str4 = this.$msg;
        Date date = this.$date;
        C24750yX.A0G(str3, 2);
        C24750yX.A0G(str4, 3);
        C24750yX.A0G(date, 4);
        StringBuilder sb = new StringBuilder();
        synchronized (c4n0.A03) {
            str = c4n0.A04.format(date);
            C24750yX.A0C(str);
        }
        sb.append(str);
        sb.append("> ");
        if (str2 != null && str2.length() != 0) {
            String strA04 = C17890lF.A00().A04();
            if (strA04 == null || strA04.length() == 0) {
                strA04 = "main";
            }
            sb.append(str2);
            sb.append(" [");
            sb.append(strA04);
            sb.append("] ");
        }
        sb.append(str3);
        sb.append(": ");
        sb.append(str4);
        if (th != null) {
            sb.append('\n');
            sb.append(AbstractC059703u.A00(th));
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        C4N0.A01(c4n0, string);
        return C0Es.A00;
    }
}
