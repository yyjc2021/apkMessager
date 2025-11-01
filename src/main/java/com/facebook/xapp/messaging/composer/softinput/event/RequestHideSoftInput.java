package com.facebook.xapp.messaging.composer.softinput.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class RequestHideSoftInput extends Enum implements ComposerEvent {
    public static final List A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ RequestHideSoftInput[] A02;
    public static final RequestHideSoftInput A03;
    public final String traceName = "RequestHideSoftInput";

    static {
        RequestHideSoftInput requestHideSoftInput = new RequestHideSoftInput();
        A03 = requestHideSoftInput;
        RequestHideSoftInput[] requestHideSoftInputArr = {requestHideSoftInput};
        A02 = requestHideSoftInputArr;
        A01 = AbstractC269016z.A00(requestHideSoftInputArr);
        A00 = AbstractC93754aD.A0x();
    }

    public RequestHideSoftInput() {
        super("INSTANCE", 0);
        this.traceName = "RequestHideSoftInput";
    }

    public static RequestHideSoftInput valueOf(String str) {
        return (RequestHideSoftInput) Enum.valueOf(RequestHideSoftInput.class, str);
    }

    public static RequestHideSoftInput[] values() {
        return (RequestHideSoftInput[]) A02.clone();
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput";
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
