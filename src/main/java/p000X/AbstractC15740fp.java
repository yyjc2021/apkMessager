package p000X;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.mindeputils.IVerboseDebuggable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fp */
/* loaded from: classes.dex */
public abstract class AbstractC15740fp implements InterfaceC15730fo, IVerboseDebuggable {
    public static final C09990Nr A0J = C09990Nr.A00("FoundActivityLifecycleInfo");
    public Activity A00;
    public Intent A01;
    public ActivityInfo A02;
    public IBinder A03;
    public Parcelable A04;
    public AbstractC15860g4 A05;
    public Object A06;
    public Object A07;
    public final EnumC15550fT A0D;
    public final C15620fd A0E;
    public final C15720fn A0F;
    public final C17140ji A0G;
    public final String A0H;
    public final boolean A0I;
    public WeakReference A08 = null;
    public WeakReference A09 = null;
    public boolean A0B = false;
    public boolean A0A = false;
    public boolean A0C = false;

    public abstract void A03(StringBuilder sb);

    public abstract boolean A04(Message message);

    public abstract boolean A05(Message message, AbstractC15860g4 abstractC15860g4);

    public abstract boolean A06(Parcel parcel);

    public abstract boolean A07(Object obj);

    private boolean A00(Parcelable parcelable) {
        IBinder iBinder;
        C15620fd c15620fd;
        Object objA01;
        C15720fn c15720fn = this.A0F;
        AnonymousClass066.A00(c15720fn);
        try {
            Method method = c15720fn.A09;
            if (method == null || (iBinder = (IBinder) method.invoke(parcelable, null)) == null || (objA01 = (c15620fd = c15720fn.A02).A01(iBinder)) == null) {
                return false;
            }
            if (c15620fd.A02(iBinder, this, objA01)) {
                return A07(this.A07);
            }
            C15720fn.A0D.A08("We were unable to parse activity info for %s from activity client record %s.", this.A0D.friendlyName, objA01);
            return false;
        } catch (Exception e) {
            C15720fn.A0D.A0C(e, "Could not get activity lifecycle state for %s from the client transaction", this.A0D.friendlyName);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x003f A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0043 A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0051 A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00ee A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00f4 A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0137 A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x013b A[Catch: all -> 0x016f, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0141 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #4 {all -> 0x016f, blocks: (B:123:0x000d, B:125:0x0012, B:127:0x001a, B:129:0x001e, B:131:0x0027, B:133:0x002b, B:135:0x002f, B:137:0x0039, B:139:0x003d, B:140:0x003f, B:142:0x0043, B:144:0x0051, B:146:0x0057, B:148:0x005b, B:181:0x00ea, B:183:0x00ee, B:184:0x00f4, B:151:0x0068, B:153:0x0070, B:155:0x0076, B:157:0x007a, B:158:0x0080, B:160:0x008c, B:162:0x0097, B:166:0x00ae, B:164:0x00a6, B:168:0x00b7, B:170:0x00bb, B:172:0x00ca, B:174:0x00d4, B:176:0x00da, B:178:0x00de, B:180:0x00e8, B:186:0x00fb, B:188:0x0105, B:143:0x0047, B:189:0x0116, B:191:0x011a, B:193:0x0122, B:195:0x0126, B:197:0x012f, B:199:0x0135, B:200:0x0137, B:202:0x013b, B:203:0x0141, B:204:0x0143, B:207:0x0156, B:209:0x0160, B:206:0x014e), top: B:224:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC15730fo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean AVg() {
        Parcelable parcelable;
        IBinder strongBinder;
        Parcelable parcelable2;
        Object objA02;
        Class clsForName;
        Field[] fieldArrA00;
        Field[] fieldArrA002;
        Class cls;
        Parcelable parcelable3;
        if (this.A0A) {
            return this.A0C;
        }
        if (!this.A0B) {
            return false;
        }
        try {
            WeakReference weakReference = this.A08;
            boolean zA06 = false;
            if (weakReference != null) {
                Message message = (Message) weakReference.get();
                if (message != null) {
                    if (this.A0I) {
                        C15720fn c15720fn = this.A0F;
                        AnonymousClass066.A00(c15720fn);
                        if (this.A04 != null) {
                            parcelable2 = this.A04;
                            if (parcelable2 == null) {
                                zA06 = A00(parcelable2);
                            } else {
                                C15620fd c15620fd = this.A0E;
                                Object obj = message.obj;
                                if (obj != null) {
                                    if (obj instanceof IBinder) {
                                        IBinder iBinder = (IBinder) obj;
                                        if (c15620fd.A02(iBinder, this, c15620fd.A01(iBinder))) {
                                            AbstractC15860g4 abstractC15860g4 = this.A05;
                                            zA06 = abstractC15860g4 == null ? A05(message, abstractC15860g4) : A04(message);
                                        }
                                    } else {
                                        C17140ji c17140ji = c15620fd.A03;
                                        C15870g5 c15870g5A00 = AbstractC15850g3.A00(obj);
                                        C15870g5 c15870g5 = c15870g5A00;
                                        if (c15870g5A00 == null) {
                                            boolean z = C15880g6.A02;
                                            boolean z2 = !z;
                                            if (!z && !C15880g6.A03) {
                                                try {
                                                    clsForName = c17140ji.forName("com.android.internal.os.SomeArgs");
                                                    fieldArrA00 = C15880g6.A00(clsForName, Object.class, "arg", 9);
                                                } catch (Exception e) {
                                                    AbstractC15890g7.A00.A04("Could not find SomeArgs class.", e);
                                                }
                                                if (fieldArrA00 == null || (fieldArrA002 = C15880g6.A00(clsForName, Integer.TYPE, "argi", 6)) == null) {
                                                    z2 = false;
                                                } else {
                                                    Arrays.toString(fieldArrA00);
                                                    Arrays.toString(fieldArrA002);
                                                    C15880g6.A01 = clsForName;
                                                    C15880g6.A05 = fieldArrA00;
                                                    C15880g6.A04 = fieldArrA002;
                                                    z2 = true;
                                                }
                                                C15880g6.A02 = !z2;
                                                C15880g6.A03 = true;
                                            }
                                            if (z2 && !(obj instanceof IBinder)) {
                                                Class cls2 = C15880g6.A01;
                                                AnonymousClass066.A00(cls2);
                                                if (cls2.isAssignableFrom(obj.getClass())) {
                                                    C15880g6 c15880g6 = new C15880g6();
                                                    c15880g6.A00 = obj;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c15870g5 = c15880g6;
                                                    try {
                                                        objA02 = c15870g5.A02();
                                                        if (objA02 != null) {
                                                            try {
                                                                IBinder iBinder2 = (IBinder) objA02;
                                                                if (iBinder2 != null && c15620fd.A02(iBinder2, this, c15620fd.A01(iBinder2))) {
                                                                    this.A05 = c15870g5;
                                                                    AbstractC15860g4 abstractC15860g42 = this.A05;
                                                                    if (abstractC15860g42 == null) {
                                                                    }
                                                                }
                                                            } catch (ClassCastException e2) {
                                                                AbstractC15890g7.A00.A04("Could not convert arg 1 to IBinder", e2);
                                                            }
                                                        }
                                                    } catch (C17860lA e3) {
                                                        AbstractC15890g7.A00.A0A(e3, "Could not get SomeArgs object arg at %d.", 1);
                                                    }
                                                }
                                            }
                                        } else {
                                            objA02 = c15870g5.A02();
                                            if (objA02 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            Object obj2 = message.obj;
                            if (obj2 != null && (cls = c15720fn.A06) != null && cls.isAssignableFrom(obj2.getClass()) && (parcelable3 = (Parcelable) obj2) != null) {
                                this.A04 = parcelable3;
                                parcelable2 = this.A04;
                                if (parcelable2 == null) {
                                }
                            }
                        }
                    }
                }
            } else {
                WeakReference weakReference2 = this.A09;
                if (weakReference2 != null) {
                    Parcel parcel = (Parcel) weakReference2.get();
                    if (parcel != null) {
                        if (this.A0I) {
                            C15720fn c15720fn2 = this.A0F;
                            AnonymousClass066.A00(c15720fn2);
                            if (this.A04 != null) {
                                parcelable = this.A04;
                                if (parcelable == null) {
                                    zA06 = A00(parcelable);
                                } else {
                                    C15620fd c15620fd2 = this.A0E;
                                    try {
                                        parcel.enforceInterface("android.app.IApplicationThread");
                                        strongBinder = parcel.readStrongBinder();
                                    } catch (Exception e4) {
                                        C15620fd.A0G.A06("Failed to parse a token from the parcel data.", e4);
                                        strongBinder = null;
                                    }
                                    if (c15620fd2.A02(strongBinder, this, c15620fd2.A01(strongBinder))) {
                                        zA06 = A06(parcel);
                                    }
                                }
                            } else {
                                Parcelable parcelableA01 = c15720fn2.A01(parcel);
                                if (parcelableA01 != null) {
                                    this.A04 = parcelableA01;
                                    parcelable = this.A04;
                                    if (parcelable == null) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    zA06 = true;
                }
            }
            this.A0C |= zA06;
            this.A0A = true;
            return zA06;
        } finally {
            this.A08 = null;
            this.A09 = null;
        }
    }

    public AbstractC15740fp(EnumC15550fT enumC15550fT, C15620fd c15620fd, C15720fn c15720fn, C17140ji c17140ji, String str, boolean z) {
        this.A0H = str;
        AnonymousClass066.A00(c17140ji);
        this.A0G = c17140ji;
        AnonymousClass066.A00(c15620fd);
        this.A0E = c15620fd;
        this.A0D = enumC15550fT;
        this.A0F = c15720fn;
        this.A0I = z;
    }

    public final void A02() throws C15930gB {
        if (!AVg()) {
            throw new C15930gB();
        }
    }

    public final String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Activity ");
        Activity activity = this.A00;
        String strA0Y = this.A0A ? "<Not Parsed>" : "Unknown";
        if (activity != null) {
            strA0Y = AnonymousClass001.A0Y(activity);
        }
        sbA0k.append(strA0Y);
        sbA0k.append(" Lifecycle ");
        sbA0k.append(this.A0H);
        sbA0k.append(" for ");
        sbA0k.append(this.A0D.friendlyName);
        sbA0k.append(' ');
        A03(sbA0k);
        return sbA0k.toString();
    }
}
