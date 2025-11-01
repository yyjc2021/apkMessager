package p000X;

import android.net.Uri;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54650RHa implements InterfaceC55840Rqn {
    public long A00;
    public C53717QYy A01;
    public InterfaceC56102Rvs A02;
    public boolean A04;
    public final RHB A05;
    public final Uri A07;
    public final C6JR A08;
    public final C52562PpV A09;
    public final InterfaceC56085Rva A0A;
    public volatile boolean A0B;
    public final /* synthetic */ RIF A0C;
    public final C53417QGi A06 = new C53417QGi();
    public boolean A03 = true;

    public C54650RHa(Uri uri, C6JR c6jr, InterfaceC56105Rw5 interfaceC56105Rw5, C52562PpV c52562PpV, RIF rif, InterfaceC56085Rva interfaceC56085Rva) {
        this.A0C = rif;
        this.A07 = uri;
        this.A05 = new RHB(interfaceC56105Rw5);
        this.A09 = c52562PpV;
        this.A0A = interfaceC56085Rva;
        this.A08 = c6jr;
        QJN.A03.getAndIncrement();
        this.A01 = A00(0L);
    }

    private C53717QYy A00(long j) {
        Uri uri = this.A07;
        String str = this.A0C.A0P;
        Map map = RIF.A0e;
        AbstractC116205dI.A04(uri, "The uri must be set.");
        return new C53717QYy(uri, null, str, map, null, 1, 6, 0L, j, -1L);
    }

    @Override // p000X.InterfaceC55840Rqn
    public void AEA() {
        this.A0B = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x020e A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[LOOP:0: B:3:0x0002->B:178:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8 A[PHI: r11
      0x00d8: PHI (r11v1 int) = (r11v0 int), (r11v6 int), (r11v0 int) binds: [B:35:0x00b6, B:46:0x00d5, B:44:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da A[Catch: all -> 0x028a, PHI: r11
      0x00da: PHI (r11v5 int) = (r11v1 int), (r11v8 int) binds: [B:47:0x00d8, B:43:0x00ce] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0159 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0175 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0185 A[Catch: all -> 0x028a, TryCatch #9 {all -> 0x028a, blocks: (B:6:0x000b, B:11:0x0027, B:12:0x0037, B:14:0x0050, B:15:0x0054, B:22:0x0071, B:24:0x007a, B:25:0x0080, B:27:0x0088, B:28:0x008e, B:30:0x0096, B:31:0x009c, B:33:0x00a4, B:34:0x00b0, B:36:0x00b8, B:41:0x00c8, B:48:0x00da, B:53:0x00e6, B:54:0x00fd, B:56:0x0105, B:58:0x010a, B:60:0x0113, B:62:0x0126, B:63:0x013c, B:65:0x0159, B:67:0x0168, B:68:0x016c, B:81:0x0195, B:95:0x01c3, B:89:0x01af, B:91:0x01b3, B:94:0x01bb, B:86:0x01aa, B:129:0x0272, B:131:0x0276, B:134:0x027e, B:136:0x0289, B:96:0x01c5, B:98:0x01c9, B:69:0x0171, B:71:0x0175, B:73:0x0179, B:75:0x017d, B:76:0x0181, B:78:0x0185, B:101:0x020e, B:103:0x0212, B:104:0x0217, B:106:0x0229, B:107:0x022d, B:109:0x0234, B:135:0x0284, B:44:0x00d0, B:46:0x00d5, B:18:0x005f, B:20:0x0066, B:82:0x0197, B:84:0x019d, B:85:0x01a0), top: B:169:0x000b, inners: #5, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    @Override // p000X.InterfaceC55840Rqn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bds() throws C51417Osy {
        InterfaceC56108Rw8 interfaceC56108Rw8;
        boolean z;
        int i;
        List listA0y;
        C54204QyI c54204QyI;
        String strA0w;
        List listA0y2;
        String strA0w2;
        List listA0y3;
        String strA0w3;
        List listA0y4;
        boolean zEquals;
        List listA0y5;
        C52562PpV c52562PpV;
        long j;
        InterfaceC56108Rw8 interfaceC56108Rw82;
        C6JR c6jr;
        InterfaceC55963RtL interfaceC55963RtL;
        InterfaceC55963RtL interfaceC55963RtL2;
        boolean z2;
        int i2;
        int iCkh = 0;
        while (!this.A0B) {
            try {
                C53417QGi c53417QGi = this.A06;
                long jB6d = c53417QGi.A00;
                C53717QYy c53717QYyA00 = A00(jB6d);
                this.A01 = c53717QYyA00;
                RHB rhb = this.A05;
                long jCfB = rhb.CfB(c53717QYyA00);
                if (this.A0B) {
                    InterfaceC56108Rw8 interfaceC56108Rw83 = this.A09.A01;
                    if (interfaceC56108Rw83 != null) {
                        long jB6d2 = interfaceC56108Rw83.B6d();
                        if (jB6d2 != -1) {
                            c53417QGi.A00 = jB6d2;
                        }
                    }
                    try {
                        rhb.close();
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (jCfB != -1) {
                    jCfB += jB6d;
                    final RIF rif = this.A0C;
                    Map map = RIF.A0e;
                    rif.A07.post(new Runnable() { // from class: X.ROt
                        public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda3";

                        @Override // java.lang.Runnable
                        public final void run() {
                            rif.A0Q = true;
                        }
                    });
                }
                RIF rif2 = this.A0C;
                InterfaceC56105Rw5 interfaceC56105Rw5 = rhb.A03;
                Map mapBAo = interfaceC56105Rw5.BAo();
                List listA0y6 = AbstractC44810L6p.A0y("icy-br", mapBAo);
                int i3 = -1;
                if (listA0y6 != null) {
                    String strA0w4 = C18N.A0w(listA0y6, 0);
                    try {
                        i = Integer.parseInt(strA0w4) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        if (i > 0) {
                            z = true;
                        } else {
                            try {
                                AbstractC50865Og0.A1V("Invalid bitrate: ", strA0w4, "IcyHeaders");
                                z = false;
                                i = -1;
                            } catch (NumberFormatException unused2) {
                                AbstractC50865Og0.A1V("Invalid bitrate header: ", strA0w4, "IcyHeaders");
                                z = false;
                                listA0y = AbstractC44810L6p.A0y("icy-genre", mapBAo);
                                c54204QyI = null;
                                if (listA0y == null) {
                                }
                                listA0y2 = AbstractC44810L6p.A0y("icy-name", mapBAo);
                                if (listA0y2 == null) {
                                }
                                listA0y3 = AbstractC44810L6p.A0y("icy-url", mapBAo);
                                if (listA0y3 == null) {
                                }
                                listA0y4 = AbstractC44810L6p.A0y("icy-pub", mapBAo);
                                if (listA0y4 == null) {
                                }
                                listA0y5 = AbstractC44810L6p.A0y("icy-metaint", mapBAo);
                                if (listA0y5 == null) {
                                }
                                Map map2 = RIF.A0e;
                                rif2.A0M = c54204QyI;
                                RHB rhb2 = rhb;
                                RHB rhb3 = rhb2;
                                if (c54204QyI != null) {
                                }
                                c52562PpV = this.A09;
                                Uri uri = this.A07;
                                Map mapBAo2 = interfaceC56105Rw5.BAo();
                                InterfaceC56085Rva interfaceC56085Rva = this.A0A;
                                RI9 ri9 = new RI9(rhb3, jB6d, jCfB);
                                c52562PpV.A01 = ri9;
                                if (c52562PpV.A00 == null) {
                                }
                                if (rif2.A0M != null) {
                                    ((RI3) interfaceC55963RtL).A0B = true;
                                }
                                if (this.A03) {
                                }
                                while (true) {
                                    j = jB6d;
                                    do {
                                        if (iCkh == 0) {
                                        }
                                    } while (jB6d <= rif2.A02 + j);
                                    c6jr.A02();
                                    rif2.A07.post(rif2.A0O);
                                }
                                interfaceC56108Rw82 = c52562PpV.A01;
                                if (interfaceC56108Rw82 != null) {
                                }
                                rhb.close();
                                if (iCkh != 0) {
                                }
                            }
                        }
                    } catch (NumberFormatException unused3) {
                        i = -1;
                    }
                } else {
                    z = false;
                    i = -1;
                }
                listA0y = AbstractC44810L6p.A0y("icy-genre", mapBAo);
                c54204QyI = null;
                if (listA0y == null) {
                    strA0w = C18N.A0w(listA0y, 0);
                    z = true;
                } else {
                    strA0w = null;
                }
                listA0y2 = AbstractC44810L6p.A0y("icy-name", mapBAo);
                if (listA0y2 == null) {
                    strA0w2 = C18N.A0w(listA0y2, 0);
                    z = true;
                } else {
                    strA0w2 = null;
                }
                listA0y3 = AbstractC44810L6p.A0y("icy-url", mapBAo);
                if (listA0y3 == null) {
                    strA0w3 = C18N.A0w(listA0y3, 0);
                    z = true;
                } else {
                    strA0w3 = null;
                }
                listA0y4 = AbstractC44810L6p.A0y("icy-pub", mapBAo);
                if (listA0y4 == null) {
                    zEquals = C18N.A0w(listA0y4, 0).equals(ConstantsKt.CAMERA_ID_BACK);
                    z = true;
                } else {
                    zEquals = false;
                }
                listA0y5 = AbstractC44810L6p.A0y("icy-metaint", mapBAo);
                if (listA0y5 == null) {
                    String strA0w5 = C18N.A0w(listA0y5, 0);
                    try {
                        i2 = Integer.parseInt(strA0w5);
                    } catch (NumberFormatException unused4) {
                    }
                    if (i2 > 0) {
                        i3 = i2;
                        c54204QyI = new C54204QyI();
                        if (i3 == -1) {
                            boolean z3 = i3 > 0;
                            AbstractC116205dI.A05(z3);
                            c54204QyI.A00 = i;
                            c54204QyI.A02 = strA0w;
                            c54204QyI.A03 = strA0w2;
                            c54204QyI.A04 = strA0w3;
                            c54204QyI.A05 = zEquals;
                            c54204QyI.A01 = i3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    } else {
                        try {
                            AbstractC50865Og0.A1V("Invalid metadata interval: ", strA0w5, "IcyHeaders");
                        } catch (NumberFormatException unused5) {
                            i3 = i2;
                            AbstractC50865Og0.A1V("Invalid metadata interval: ", strA0w5, "IcyHeaders");
                            if (z) {
                            }
                            Map map22 = RIF.A0e;
                            rif2.A0M = c54204QyI;
                            RHB rhb22 = rhb;
                            RHB rhb32 = rhb22;
                            if (c54204QyI != null) {
                            }
                            c52562PpV = this.A09;
                            Uri uri2 = this.A07;
                            Map mapBAo22 = interfaceC56105Rw5.BAo();
                            InterfaceC56085Rva interfaceC56085Rva2 = this.A0A;
                            RI9 ri92 = new RI9(rhb32, jB6d, jCfB);
                            c52562PpV.A01 = ri92;
                            if (c52562PpV.A00 == null) {
                            }
                            if (rif2.A0M != null) {
                            }
                            if (this.A03) {
                            }
                            while (true) {
                                j = jB6d;
                                do {
                                    if (iCkh == 0) {
                                    }
                                } while (jB6d <= rif2.A02 + j);
                                c6jr.A02();
                                rif2.A07.post(rif2.A0O);
                            }
                            interfaceC56108Rw82 = c52562PpV.A01;
                            if (interfaceC56108Rw82 != null) {
                            }
                            rhb.close();
                            if (iCkh != 0) {
                            }
                        }
                        if (z) {
                            c54204QyI = new C54204QyI();
                            if (i3 == -1) {
                            }
                        }
                    }
                } else if (z) {
                }
                Map map222 = RIF.A0e;
                rif2.A0M = c54204QyI;
                RHB rhb222 = rhb;
                RHB rhb322 = rhb222;
                if (c54204QyI != null) {
                    int i4 = c54204QyI.A01;
                    rhb322 = rhb222;
                    if (i4 != -1) {
                        RH8 rh8 = new RH8();
                        AbstractC116205dI.A05(C18O.A1T(i4));
                        rh8.A02 = rhb;
                        rh8.A01 = i4;
                        rh8.A03 = this;
                        rh8.A04 = new byte[1];
                        rh8.A00 = i4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C52818Ptw c52818Ptw = new C52818Ptw();
                        c52818Ptw.A00 = 0;
                        c52818Ptw.A01 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        InterfaceC56102Rvs interfaceC56102RvsA00 = RIF.A00(c52818Ptw, rif2);
                        this.A02 = interfaceC56102RvsA00;
                        interfaceC56102RvsA00.AVT(RIF.A0d);
                        rhb322 = rh8;
                    }
                }
                c52562PpV = this.A09;
                Uri uri22 = this.A07;
                Map mapBAo222 = interfaceC56105Rw5.BAo();
                InterfaceC56085Rva interfaceC56085Rva22 = this.A0A;
                RI9 ri922 = new RI9(rhb322, jB6d, jCfB);
                c52562PpV.A01 = ri922;
                if (c52562PpV.A00 == null) {
                    InterfaceC55963RtL[] interfaceC55963RtLArrAKM = c52562PpV.A02.AKM(uri22, mapBAo222);
                    int length = interfaceC55963RtLArrAKM.length;
                    ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(length);
                    if (length == 1) {
                        interfaceC55963RtL2 = interfaceC55963RtLArrAKM[0];
                        c52562PpV.A00 = interfaceC55963RtL2;
                    } else {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                break;
                            }
                            InterfaceC55963RtL interfaceC55963RtL3 = interfaceC55963RtLArrAKM[i5];
                            try {
                            } catch (EOFException unused6) {
                                if (c52562PpV.A00 == null) {
                                }
                            } catch (Throwable th) {
                                AbstractC116205dI.A06(c52562PpV.A00 != null || ri922.A02 == jB6d);
                                ri922.A01 = 0;
                                throw th;
                            }
                            if (interfaceC55963RtL3.DBG(ri922)) {
                                c52562PpV.A00 = interfaceC55963RtL3;
                                ri922.A01 = 0;
                                break;
                            }
                            builderBuilderWithExpectedSize.addAll(interfaceC55963RtL3.BEZ());
                            if (c52562PpV.A00 == null) {
                                z2 = false;
                                if (ri922.A02 == jB6d) {
                                    z2 = true;
                                }
                            }
                            AbstractC116205dI.A06(z2);
                            ri922.A01 = 0;
                            i5++;
                        }
                        interfaceC55963RtL2 = c52562PpV.A00;
                        if (interfaceC55963RtL2 == null) {
                            String strA0k = AbstractC10760Rg.A0k(AbstractC93724aA.A00(807), new Joiner(", ").join(AbstractC29301Ir.A04(new C51154Ol6(8), ImmutableList.copyOf(interfaceC55963RtLArrAKM))), AbstractC93724aA.A00(516));
                            AbstractC116205dI.A01(uri22);
                            ImmutableList immutableListBuild = builderBuilderWithExpectedSize.build();
                            C51417Osy c51417Osy = new C51417Osy(strA0k, null, 1, false);
                            c51417Osy.uri = uri22;
                            c51417Osy.sniffFailures = ImmutableList.copyOf((Collection) immutableListBuild);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            throw c51417Osy;
                        }
                    }
                    interfaceC55963RtL2.BTS(interfaceC56085Rva22);
                }
                if (rif2.A0M != null && (interfaceC55963RtL = c52562PpV.A00) != null && (interfaceC55963RtL instanceof RI3)) {
                    ((RI3) interfaceC55963RtL).A0B = true;
                }
                if (this.A03) {
                    long j2 = this.A00;
                    InterfaceC55963RtL interfaceC55963RtL4 = c52562PpV.A00;
                    AbstractC116205dI.A01(interfaceC55963RtL4);
                    interfaceC55963RtL4.CuT(jB6d, j2);
                    this.A03 = false;
                }
                while (true) {
                    j = jB6d;
                    do {
                        if (iCkh == 0) {
                            if (this.A0B) {
                                break;
                            }
                            try {
                                c6jr = this.A08;
                                c6jr.A00();
                                InterfaceC55963RtL interfaceC55963RtL5 = c52562PpV.A00;
                                AbstractC116205dI.A01(interfaceC55963RtL5);
                                InterfaceC56108Rw8 interfaceC56108Rw84 = c52562PpV.A01;
                                AbstractC116205dI.A01(interfaceC56108Rw84);
                                iCkh = interfaceC55963RtL5.Ckh(interfaceC56108Rw84, c53417QGi);
                                InterfaceC56108Rw8 interfaceC56108Rw85 = c52562PpV.A01;
                                jB6d = interfaceC56108Rw85 != null ? interfaceC56108Rw85.B6d() : -1L;
                            } catch (InterruptedException unused7) {
                                throw new InterruptedIOException();
                            }
                        } else if (iCkh == 1) {
                            iCkh = 0;
                        }
                    } while (jB6d <= rif2.A02 + j);
                    c6jr.A02();
                    rif2.A07.post(rif2.A0O);
                }
                interfaceC56108Rw82 = c52562PpV.A01;
                if (interfaceC56108Rw82 != null) {
                    long jB6d3 = interfaceC56108Rw82.B6d();
                    if (jB6d3 != -1) {
                        c53417QGi.A00 = jB6d3;
                    }
                }
                try {
                    rhb.close();
                } catch (IOException unused8) {
                }
                if (iCkh != 0) {
                    return;
                }
            } catch (Throwable th2) {
                if (iCkh != 1 && (interfaceC56108Rw8 = this.A09.A01) != null) {
                    long jB6d4 = interfaceC56108Rw8.B6d();
                    if (jB6d4 != -1) {
                        this.A06.A00 = jB6d4;
                    }
                }
                try {
                    this.A05.close();
                } catch (IOException unused9) {
                }
                throw th2;
            }
        }
    }
}
