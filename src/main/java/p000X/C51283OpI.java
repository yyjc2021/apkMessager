package p000X;

import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreActions$CallDelta;
import com.meta.warp.core.api.engine.video.VideoCallState;

/* renamed from: X.OpI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51283OpI extends C24420xj {

    /* renamed from: $t */
    public final int f3092$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C51283OpI(Object obj, int i) {
        Class cls;
        String str;
        String str2;
        this.f3092$t = i;
        switch (i) {
            case 0:
                cls = JAW.class;
                str = "getTreeState()Lcom/facebook/litho/TreeState;";
                str2 = "treeState";
                break;
            case 1:
            case 2:
                cls = WarpMessengerCallEngine.class;
                str = "getCurrentDelta()Lcom/facebook/wearable/common/comms/rtc/callengine2/callcore/proto/CallCoreActions$CallDelta;";
                str2 = "currentDelta";
                break;
            case 3:
            case 4:
                cls = WarpMessengerCallEngine.class;
                str = "getCachedVideoState()Lcom/meta/warp/core/api/engine/video/VideoCallState;";
                str2 = "cachedVideoState";
                break;
            case 5:
                cls = RZ7.class;
                str = "getDayOfMonth()Ljava/lang/Integer;";
                str2 = "dayOfMonth";
                break;
            case 6:
                cls = RZB.class;
                str = "getHour()Ljava/lang/Integer;";
                str2 = "hour";
                break;
            case 7:
                cls = RZB.class;
                str = "getHourOfAmPm()Ljava/lang/Integer;";
                str2 = "hourOfAmPm";
                break;
            case 8:
                cls = RZB.class;
                str = "getMinute()Ljava/lang/Integer;";
                str2 = "minute";
                break;
            case 9:
                cls = RZ7.class;
                str = "getMonthNumber()Ljava/lang/Integer;";
                str2 = "monthNumber";
                break;
            case 10:
                cls = RZC.class;
                str = "getTotalHoursAbs()Ljava/lang/Integer;";
                str2 = "totalHoursAbs";
                break;
            case 11:
                cls = RZC.class;
                str = "getMinutesOfHour()Ljava/lang/Integer;";
                str2 = "minutesOfHour";
                break;
            case 12:
                cls = RZC.class;
                str = "getSecondsOfMinute()Ljava/lang/Integer;";
                str2 = "secondsOfMinute";
                break;
            default:
                cls = RZB.class;
                str = "getSecond()Ljava/lang/Integer;";
                str2 = "second";
                break;
        }
        super(cls, obj, str2, str);
    }

    @Override // p000X.C24420xj, p000X.AbstractC24430xk
    public void A02(Object obj) {
        if (2 - this.f3092$t != 0) {
            ((WarpMessengerCallEngine) this.receiver).A06 = (VideoCallState) obj;
        } else {
            ((WarpMessengerCallEngine) this.receiver).A00 = (CallCoreActions$CallDelta) obj;
        }
    }

    @Override // p000X.C24420xj, p000X.InterfaceC09150Je
    public Object get() {
        switch (this.f3092$t) {
            case 0:
                return ((JAW) this.receiver).A05;
            case 1:
            case 2:
                return ((WarpMessengerCallEngine) this.receiver).A00;
            case 3:
            case 4:
            default:
                return ((WarpMessengerCallEngine) this.receiver).A06;
            case 5:
                return ((RZ7) this.receiver).A00;
            case 6:
                return ((RZB) this.receiver).A00;
            case 7:
                return ((RZB) this.receiver).A01;
            case 8:
                return ((RZB) this.receiver).A02;
            case 9:
                return ((RZ7) this.receiver).A02;
            case 10:
                return ((RZC) this.receiver).A03;
            case 11:
                return ((RZC) this.receiver).A01;
            case 12:
                return ((RZC) this.receiver).A02;
            case 13:
                return ((RZB) this.receiver).A04;
        }
    }
}
