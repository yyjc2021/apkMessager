package p000X;

import android.media.AudioAttributes;
import android.net.Uri;
import java.io.Serializable;

/* renamed from: X.3lU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C3lU implements Serializable {
    public final boolean _shouldVibrate;
    public final String _soundUri;
    public final AudioAttributes audioAttributes;
    public final String channelId;
    public final String groupId;
    public final int importance;
    public final EnumC78793lM light;
    public final String name;
    public final EnumC78803lN notifyVibrate;
    public boolean showBadge;

    public C3lU(AudioAttributes audioAttributes, Uri uri, EnumC78793lM enumC78793lM, EnumC78803lN enumC78803lN, String str, String str2, String str3, int i, boolean z) {
        this.channelId = str;
        this.name = str2;
        this.importance = i;
        this.light = enumC78793lM;
        this._shouldVibrate = z;
        this.notifyVibrate = enumC78803lN;
        this.audioAttributes = audioAttributes;
        this.groupId = str3;
        this._soundUri = uri != null ? uri.toString() : null;
    }
}
