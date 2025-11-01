package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.ipc.media.data.MediaIdKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class FfQ {
    public FbUserSession A00;
    public ImmutableList A01;
    public Map A02;
    public Map A03;
    public Set A04;
    public Set A05;

    public ImmutableList A00(MediaIdKey mediaIdKey) {
        Map map = this.A03;
        return map.containsKey(mediaIdKey) ? ImmutableList.copyOf((Collection) map.get(mediaIdKey)) : this.A01;
    }
}
