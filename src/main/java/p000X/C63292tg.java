package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.messenger.warmup.ClassPreloader;
import com.facebook.messenger.warmup.TLTVClassPreloader;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.model.PresenceList;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.2tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63292tg implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f225$t;
    public final Object A00;

    public C63292tg(Object obj, int i) {
        this.f225$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public final void CO9(Context context, Intent intent, C0NL c0nl) throws ClassNotFoundException {
        int iA00;
        int i;
        DialogC37024HhJ dialogC37024HhJ;
        int i2;
        ImmutableList immutableListA0c;
        switch (this.f225$t) {
            case 0:
                iA00 = C0D8.A00(217309588);
                C33641cN c33641cN = (C33641cN) this.A00;
                Set set = C33641cN.A0P;
                if (!c33641cN.A0N.get()) {
                    i = -1367035947;
                    break;
                } else {
                    DialogC37024HhJ dialogC37024HhJ2 = c33641cN.A06;
                    if (dialogC37024HhJ2 != null && dialogC37024HhJ2.isShowing() && (dialogC37024HhJ = c33641cN.A06) != null) {
                        dialogC37024HhJ.dismiss();
                    }
                    i = -1755420011;
                    break;
                }
                break;
            case 1:
                final FbUserSession fbUserSession = (FbUserSession) this.A00;
                final C3OE c3oe = (C3OE) AbstractC272018e.A05(131346);
                C18N.A14(c3oe.A01).execute(new Runnable() { // from class: X.3YH
                    public static final String __redex_internal_original_name = "WarmupHelper$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        int i3;
                        C02M.A05("preloadClasses", -787699449);
                        try {
                            ClassMarkerLoader.loadIsClassPreloadRunMarker();
                            ClassPreloader.preloadClasses();
                            TLTVClassPreloader.preloadClasses();
                            ((C2B0) c3oe.A02.get()).A01(fbUserSession);
                            i3 = -29667666;
                        } finally {
                            try {
                                C02M.A00(i3);
                            } catch (Throwable th) {
                            }
                        }
                        C02M.A00(i3);
                    }
                });
                ClassMarkerLoader.loadIsBackgroundRestartFinishMarker();
                return;
            case 2:
                iA00 = C18P.A04(intent, 1007367763);
                if (AnonymousClass001.A1W("com.facebook.orca.contacts.CONTACTS_UPLOAD_STATE_CHANGED", intent)) {
                    ContactsUploadState contactsUploadState = (ContactsUploadState) intent.getParcelableExtra("state");
                    if ((contactsUploadState != null ? contactsUploadState.A03 : null) == EnumC46566MFt.RUNNING) {
                        ((DefaultPresenceManager) this.A00).ARs();
                    }
                }
                i = 1144884502;
                break;
            case 3:
                iA00 = C0D8.A00(-1935592919);
                ((DefaultPresenceManager) this.A00).ARs();
                i = -351974248;
                break;
            case 4:
                iA00 = C0D8.A00(-1710504696);
                ((DefaultPresenceManager) this.A00).ARs();
                i = 1548675989;
                break;
            case 5:
                iA00 = C0D8.A00(-1610476825);
                C24750yX.A0G(intent, 1);
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A00;
                String stringExtra = intent.getStringExtra("extra_topic_name");
                String stringExtra2 = intent.getStringExtra("extra_request_id");
                PresenceList presenceList = (PresenceList) intent.getParcelableExtra("extra_presence_map");
                boolean booleanExtra = intent.getBooleanExtra("extra_full_list", false);
                if (C24750yX.areEqual(stringExtra, "/t_p") && booleanExtra) {
                    defaultPresenceManager.A05.set(true);
                }
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                DefaultPresenceManager.A0F(new C56J(fbUserSessionA06, defaultPresenceManager, presenceList, stringExtra, booleanExtra), defaultPresenceManager);
                ConcurrentMap concurrentMap = defaultPresenceManager.A0x;
                Collection collectionValues = concurrentMap.values();
                if (collectionValues == null || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((C51262Oq) it.next()).A08 && (i2 = i2 + 1) < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                } else {
                    i2 = 0;
                }
                int size = concurrentMap.size() - i2;
                Integer numA00 = DefaultPresenceManager.A06(defaultPresenceManager).A00();
                C83423u4 c83423u4 = (C83423u4) defaultPresenceManager.A0W.A00.get();
                if (presenceList == null || (immutableListA0c = presenceList.A00) == null) {
                    immutableListA0c = C18N.A0c();
                }
                c83423u4.A00(fbUserSessionA06, immutableListA0c, numA00, stringExtra2, C05A.A07(new C03R("totalActiveUsers", String.valueOf(i2)), new C03R("totalInactiveUsers", String.valueOf(size))));
                i = 1920958805;
                break;
            default:
                ZeroNativeRequestInterceptor zeroNativeRequestInterceptor = (ZeroNativeRequestInterceptor) this.A00;
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession3 = C19p.A07;
                zeroNativeRequestInterceptor.onZeroRatingStateChanged(C1BN.A06(interfaceC90234Iy2));
                return;
        }
        C0D8.A01(i, iA00);
    }
}
