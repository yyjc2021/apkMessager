package p000X;

import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoReceiver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSender;

/* renamed from: X.RsQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC55922RsQ {
    void addLocalVideoReceiver(IVideoReceiver iVideoReceiver, int i, int i2);

    void addLocalVideoSender(IVideoSender iVideoSender, int i, int i2);

    void removeLocalVideoReceiver(IVideoReceiver iVideoReceiver);

    void removeLocalVideoSender(IVideoSender iVideoSender);
}
