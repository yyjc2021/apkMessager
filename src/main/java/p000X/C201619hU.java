package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.9hU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201619hU {
    public Uri A00;
    public FbUserSession A01;
    public C2CD A02;
    public C2CD A03;
    public C4ZN A04;
    public C6BA A05;
    public VideoPlayerParams A06;
    public InterfaceC22177Ah5 A07;
    public String A08;
    public String A09;
    public Map A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201619hU)) {
                C201619hU c201619hU = (C201619hU) obj;
                if (C24750yX.areEqual(this.A08, c201619hU.A08)) {
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = c201619hU.A01;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    VideoPlayerParams videoPlayerParams = this.A06;
                    VideoPlayerParams videoPlayerParams2 = c201619hU.A06;
                    if (videoPlayerParams != null) {
                        if (!videoPlayerParams.equals(videoPlayerParams2)) {
                            return false;
                        }
                    } else if (videoPlayerParams2 != null) {
                        return false;
                    }
                    InterfaceC22177Ah5 interfaceC22177Ah5 = this.A07;
                    InterfaceC22177Ah5 interfaceC22177Ah52 = c201619hU.A07;
                    if (interfaceC22177Ah5 != null) {
                        if (!interfaceC22177Ah5.equals(interfaceC22177Ah52)) {
                            return false;
                        }
                    } else if (interfaceC22177Ah52 != null) {
                        return false;
                    }
                    if (this.A0B == c201619hU.A0B) {
                        Uri uri = this.A00;
                        Uri uri2 = c201619hU.A00;
                        if (uri != null) {
                            if (!uri.equals(uri2)) {
                                return false;
                            }
                        } else if (uri2 != null) {
                            return false;
                        }
                        C2CD c2cd = this.A02;
                        C2CD c2cd2 = c201619hU.A02;
                        if (c2cd != null) {
                            if (!c2cd.equals(c2cd2)) {
                                return false;
                            }
                        } else if (c2cd2 != null) {
                            return false;
                        }
                        C2CD c2cd3 = this.A03;
                        C2CD c2cd4 = c201619hU.A03;
                        if (c2cd3 != null) {
                            if (!c2cd3.equals(c2cd4)) {
                                return false;
                            }
                        } else if (c2cd4 != null) {
                            return false;
                        }
                        C4ZN c4zn = this.A04;
                        C4ZN c4zn2 = c201619hU.A04;
                        if (c4zn != null) {
                            if (!c4zn.equals(c4zn2)) {
                                return false;
                            }
                        } else if (c4zn2 != null) {
                            return false;
                        }
                        if (this.A0D == c201619hU.A0D) {
                            C6BA c6ba = this.A05;
                            C6BA c6ba2 = c201619hU.A05;
                            if (c6ba != null) {
                                if (!c6ba.equals(c6ba2)) {
                                    return false;
                                }
                            } else if (c6ba2 != null) {
                                return false;
                            }
                            if (this.A0C == c201619hU.A0C) {
                                Map map = this.A0A;
                                Map map2 = c201619hU.A0A;
                                if (map != null) {
                                    if (!map.equals(map2)) {
                                        return false;
                                    }
                                } else if (map2 != null) {
                                    return false;
                                }
                                String str = this.A09;
                                String str2 = c201619hU.A09;
                                if (str != null) {
                                    if (!str.equals(str2)) {
                                        return false;
                                    }
                                } else if (str2 != null) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A08, this.A01, this.A06, this.A07, Boolean.valueOf(this.A0B), this.A00, this.A02, this.A03, this.A04, Boolean.valueOf(this.A0D), this.A05, Boolean.valueOf(this.A0C), this.A0A, this.A09, getClass()});
    }
}
