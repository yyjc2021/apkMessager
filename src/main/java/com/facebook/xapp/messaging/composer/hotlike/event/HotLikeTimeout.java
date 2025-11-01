package com.facebook.xapp.messaging.composer.hotlike.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class HotLikeTimeout extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ HotLikeTimeout[] A02;
    public static final HotLikeTimeout A03;
    public final String traceName = "HotLikeTimeout";

    static {
        HotLikeTimeout hotLikeTimeout = new HotLikeTimeout();
        A03 = hotLikeTimeout;
        HotLikeTimeout[] hotLikeTimeoutArr = {hotLikeTimeout};
        A02 = hotLikeTimeoutArr;
        A01 = AbstractC269016z.A00(hotLikeTimeoutArr);
        A00 = AbstractC93754aD.A0x();
    }

    public HotLikeTimeout() {
        super("INSTANCE", 0);
        this.traceName = "HotLikeTimeout";
    }

    public static HotLikeTimeout valueOf(String str) {
        return (HotLikeTimeout) Enum.valueOf(HotLikeTimeout.class, str);
    }

    public static HotLikeTimeout[] values() {
        return (HotLikeTimeout[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.hotlike.event.HotLikeTimeout";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return this.traceName;
    }
}
