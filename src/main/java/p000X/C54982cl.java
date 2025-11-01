package p000X;

import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.VideoData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2cl */
/* loaded from: classes2.dex */
public final class C54982cl {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public EnumC55002cn A04;
    public AudioData A05;
    public EphemeralMediaData A06;
    public ImageData A07;
    public VideoData A08;
    public Integer A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public Map A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public byte[] A0R;
    public final String A0S;
    public final String A0T;

    public C54982cl(Attachment attachment) {
        this.A03 = -1L;
        String str = attachment.A0K;
        Preconditions.checkNotNull(str);
        this.A0S = str;
        String str2 = attachment.A0M;
        Preconditions.checkNotNull(str2);
        this.A0T = str2;
        this.A0G = attachment.A0H;
        this.A0K = attachment.A0N;
        this.A0H = attachment.A0I;
        this.A00 = attachment.A00;
        this.A07 = attachment.A07;
        this.A08 = attachment.A08;
        this.A05 = attachment.A05;
        this.A0C = attachment.A0D;
        this.A06 = attachment.A06;
        this.A0D = attachment.A0E;
        this.A0R = attachment.A0T;
        this.A0J = attachment.A0L;
        ImmutableMap immutableMap = attachment.A09;
        this.A0N = immutableMap == null ? AnonymousClass001.A0w() : new HashMap(immutableMap);
        this.A02 = attachment.A02;
        this.A04 = attachment.A04;
        this.A01 = attachment.A01;
        this.A0F = attachment.A0G;
        this.A0L = attachment.A0O;
        this.A03 = attachment.A03;
        this.A0M = attachment.A0P;
        this.A0A = attachment.A0B;
        this.A0Q = attachment.A0S;
        this.A0E = attachment.A0F;
        this.A0I = attachment.A0J;
        this.A09 = attachment.A0A;
        this.A0P = attachment.A0R;
        this.A0B = attachment.A0C;
        this.A0O = attachment.A0Q;
    }

    public C54982cl(String str, String str2) {
        this.A03 = -1L;
        if (str != null) {
            this.A0S = str;
            if (str2 != null) {
                this.A0T = str2;
                return;
            }
            Preconditions.checkNotNull(str2);
        } else {
            Preconditions.checkNotNull(str);
        }
        throw C0RU.createAndThrow();
    }
}
