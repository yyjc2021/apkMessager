package p000X;

import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.03A, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C03A {
    public static Integer[] A00;
    public static final long[] A01 = new long[C0RG.A00(39).length];
    public static final String[] A02 = new String[C0RG.A00(39).length];

    static {
        String str;
        Integer[] numArrA00 = C0RG.A00(39);
        int length = numArrA00.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Integer num = numArrA00[i];
            String[] strArr = A02;
            int i3 = i2 + 1;
            switch (num.intValue()) {
                case 1:
                    str = "MemFree:";
                    break;
                case 2:
                    str = "Buffers:";
                    break;
                case 3:
                    str = "Cached:";
                    break;
                case 4:
                    str = "Dirty:";
                    break;
                case 5:
                    str = "Writeback:";
                    break;
                case 6:
                    str = "AnonPages:";
                    break;
                case 7:
                case 26:
                    str = "Shmem:";
                    break;
                case 8:
                    str = "Slab:";
                    break;
                case 9:
                    str = "KernelStack:";
                    break;
                case 10:
                    str = "PageTables:";
                    break;
                case 11:
                    str = "Bounce:";
                    break;
                case 12:
                    str = "WritebackTmp:";
                    break;
                case 13:
                    str = "MemAvailable:";
                    break;
                case 14:
                    str = "SwapCached:";
                    break;
                case 15:
                    str = "Active:";
                    break;
                case 16:
                    str = "Inactive:";
                    break;
                case 17:
                    str = "Active(anon):";
                    break;
                case 18:
                    str = "Inactive(anon):";
                    break;
                case 19:
                    str = "Active(file):";
                    break;
                case 20:
                    str = "Inactive(file):";
                    break;
                case 21:
                    str = "Unevictable:";
                    break;
                case 22:
                    str = "Mlocked:";
                    break;
                case 23:
                    str = "SwapTotal:";
                    break;
                case 24:
                    str = "SwapFree:";
                    break;
                case 25:
                    str = "Mapped:";
                    break;
                case 27:
                    str = "SReclaimable:";
                    break;
                case 28:
                    str = "SUnreclaim:";
                    break;
                case 29:
                    str = "NFS_Unstable:";
                    break;
                case 30:
                    str = "ION_heap:";
                    break;
                case 31:
                    str = "ION_page_pool:";
                    break;
                case 32:
                    str = "CommitLimit:";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    str = "Committed_AS:";
                    break;
                case 34:
                    str = "VmallocTotal:";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    str = "VmallocUsed:";
                    break;
                case 36:
                    str = "VmallocChunk:";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    str = "CmaTotal:";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    str = "CmaFree:";
                    break;
                default:
                    str = "MemTotal:";
                    break;
            }
            strArr[i2] = str;
            i++;
            i2 = i3;
        }
        Integer[] numArr = new Integer[39];
        System.arraycopy(new Integer[]{C0RG.A07, C0RG.A09, C0RG.A0B, C0RG.A0u, C0RG.A05, C0RG.A03, C0RG.A0C, C0RG.A0N, C0RG.A0W, C0RG.A0V, C0RG.A0Q, C0RG.A0R, C0RG.A0Y, C0RG.A01, C0RG.A08, C0RG.A0A, C0RG.A0D, C0RG.A0O, C0RG.A0P, C0RG.A1O, C0RG.A0I, C0RG.A0F, C0RG.A0M, C0RG.A02, C0RG.A15, C0RG.A0J, C0RG.A1G}, 0, numArr, 0, 27);
        System.arraycopy(new Integer[]{C0RG.A0K, C0RG.A0L, C0RG.A06, C0RG.A0H, C0RG.A0G, C0RG.A00, C0RG.A0E, C0RG.A0U, C0RG.A0S, C0RG.A0T, C0RG.A0j, C0RG.A04}, 0, numArr, 27, 12);
        A00 = numArr;
    }

    public static void A00() {
        String[] strArr = A02;
        AbstractC17930lJ.A00.A01("/proc/meminfo", A01, strArr, -1L);
    }
}
