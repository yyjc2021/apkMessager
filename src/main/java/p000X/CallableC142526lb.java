package p000X;

import android.database.Cursor;
import android.net.Uri;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.6lb */
/* loaded from: classes4.dex */
public final class CallableC142526lb implements Callable {
    public final C201389gz A00;
    public final /* synthetic */ C142516la A01;

    public CallableC142526lb(C142516la c142516la, C201389gz c201389gz) {
        this.A01 = c142516la;
        this.A00 = c201389gz;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0173  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        EB8 eb8;
        C7YT c7yt;
        int i;
        int i2;
        int i3;
        C142516la c142516la = this.A01;
        synchronized (c142516la) {
            eb8 = c142516la.A00;
        }
        if (eb8 == null) {
            throw AnonymousClass001.A0P("Must set cursor params before querying.");
        }
        C201389gz c201389gz = this.A00;
        Cursor cursorA01 = c201389gz != null ? c201389gz.A00 : C09J.A01(c142516la.A04, eb8.B8O(), eb8.BCs(), eb8.BEm(), eb8.B7t(), null, 521999178);
        if (cursorA01 == null) {
            throw AnonymousClass001.A0P("Null cursor");
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        if (c201389gz != null) {
            builder.addAll(c201389gz.A01);
        }
        int columnIndex = cursorA01.getColumnIndex(eb8.AiU());
        if (columnIndex >= 0) {
            int columnIndex2 = cursorA01.getColumnIndex(eb8.Akj());
            int columnIndex3 = cursorA01.getColumnIndex(eb8.ArO());
            if (columnIndex3 < 0) {
                C18960nH.A0E("GalleryDataService", "No height in this cursor");
            }
            int columnIndex4 = cursorA01.getColumnIndex(eb8.BOg());
            if (columnIndex4 < 0) {
                C18960nH.A0E("GalleryDataService", "No width in this cursor");
            }
            int columnIndex5 = cursorA01.getColumnIndex(eb8.B0R());
            int columnIndex6 = cursorA01.getColumnIndex(eb8.AcX());
            int columnIndex7 = cursorA01.getColumnIndex(eb8.Aol());
            int columnIndex8 = cursorA01.getColumnIndex(eb8.B3b());
            int columnIndex9 = cursorA01.getColumnIndex(eb8.Aii());
            int i4 = 0;
            while (true) {
                if (!cursorA01.moveToNext()) {
                    cursorA01.close();
                    c7yt = new C7YT();
                    ImmutableList immutableListBuild = builder.build();
                    c7yt.A01 = immutableListBuild;
                    C2N6.A07(immutableListBuild, "result");
                    break;
                }
                if (i4 == 100 && c201389gz == null) {
                    c7yt = new C7YT();
                    ImmutableList immutableListBuild2 = builder.build();
                    c7yt.A01 = immutableListBuild2;
                    C2N6.A07(immutableListBuild2, "result");
                    c7yt.A00 = cursorA01;
                    break;
                }
                String string = cursorA01.getString(columnIndex);
                if (string != null) {
                    String string2 = columnIndex2 > -1 ? cursorA01.getString(columnIndex2) : null;
                    long j = columnIndex7 > -1 ? cursorA01.getLong(columnIndex7) : 0L;
                    if (columnIndex4 > -1) {
                        i = cursorA01.getInt(columnIndex4);
                        if (i <= 0) {
                        }
                        if (columnIndex3 <= -1) {
                            i2 = cursorA01.getInt(columnIndex3);
                            if (i2 <= 0) {
                            }
                            String string3 = columnIndex5 > -1 ? cursorA01.getString(columnIndex5) : null;
                            String string4 = columnIndex6 > -1 ? cursorA01.getString(columnIndex6) : null;
                            long j2 = cursorA01.getLong(columnIndex9) * 1000;
                            i3 = cursorA01.getInt(columnIndex8);
                            C22535AnF c22535AnF = new C22535AnF();
                            c22535AnF.A00(Uri.fromFile(AnonymousClass001.A0G(string)));
                            c22535AnF.A04 = string2 != null ? Long.parseLong(string2) : 0L;
                            if (i3 != 90) {
                                boolean z = false;
                                int i5 = i;
                                if (i3 == 270) {
                                    z = true;
                                    i5 = i2;
                                }
                                c22535AnF.A02 = i5;
                                if (z) {
                                    i2 = i;
                                }
                                c22535AnF.A00 = i2;
                                if (string3 == null) {
                                    string3 = "";
                                }
                                c22535AnF.A09 = string3;
                                if (string4 == null) {
                                    string4 = "";
                                }
                                c22535AnF.A08 = string4;
                                c22535AnF.A05 = j;
                                c22535AnF.A03 = j2;
                                builder.add((Object) new GalleryMediaItem(c22535AnF));
                                i4++;
                            }
                        } else {
                            i2 = 0;
                        }
                        C18960nH.A0N("GalleryDataService", "Error parsing height: %s", AnonymousClass001.A1Z(i2));
                        if (columnIndex5 > -1) {
                        }
                        if (columnIndex6 > -1) {
                        }
                        long j22 = cursorA01.getLong(columnIndex9) * 1000;
                        i3 = cursorA01.getInt(columnIndex8);
                        C22535AnF c22535AnF2 = new C22535AnF();
                        c22535AnF2.A00(Uri.fromFile(AnonymousClass001.A0G(string)));
                        c22535AnF2.A04 = string2 != null ? Long.parseLong(string2) : 0L;
                        if (i3 != 90) {
                        }
                    } else {
                        i = 0;
                    }
                    C18960nH.A0N("GalleryDataService", "Error parsing width: %s", AnonymousClass001.A1Z(i));
                    if (columnIndex3 <= -1) {
                    }
                    C18960nH.A0N("GalleryDataService", "Error parsing height: %s", AnonymousClass001.A1Z(i2));
                    if (columnIndex5 > -1) {
                    }
                    if (columnIndex6 > -1) {
                    }
                    long j222 = cursorA01.getLong(columnIndex9) * 1000;
                    i3 = cursorA01.getInt(columnIndex8);
                    C22535AnF c22535AnF22 = new C22535AnF();
                    c22535AnF22.A00(Uri.fromFile(AnonymousClass001.A0G(string)));
                    c22535AnF22.A04 = string2 != null ? Long.parseLong(string2) : 0L;
                    if (i3 != 90) {
                    }
                }
            }
        } else {
            C18960nH.A0E("GalleryDataService", "No data in this cursor");
            c7yt = new C7YT();
        }
        C201389gz c201389gz2 = new C201389gz();
        c201389gz2.A00 = c7yt.A00;
        ImmutableList immutableList = c7yt.A01;
        C2N6.A07(immutableList, "result");
        c201389gz2.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201389gz2;
    }
}
