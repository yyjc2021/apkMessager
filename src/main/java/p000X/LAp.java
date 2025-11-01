package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Binder;
import android.os.SystemClock;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.util.Patterns;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.growth.model.DeviceOwnerData;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxCameraFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.oxygen.preloads.integration.appupdates.orca.AppUpdatePreferenceFragment;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LAp implements Callable {

    /* renamed from: $t */
    public final int f2681$t;
    public final Object A00;

    @NeverInline
    public LAp(Object obj, int i) {
        this.f2681$t = i;
        this.A00 = obj;
    }

    public static ListenableFuture A00(AnonymousClass469 anonymousClass469, Object obj, int i) {
        return anonymousClass469.submit(new LAp(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:665:0x00a4, code lost:
    
        r7 = p000X.C0RG.A0N;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0094 A[Catch: IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, TRY_ENTER, TryCatch #11 {IOException | RuntimeException | JSONException -> 0x0415, blocks: (B:469:0x0006, B:470:0x0010, B:470:0x0010, B:470:0x0010, B:472:0x0016, B:472:0x0016, B:472:0x0016, B:512:0x00a4, B:512:0x00a4, B:512:0x00a4, B:529:0x011a, B:529:0x011a, B:529:0x011a, B:530:0x012d, B:530:0x012d, B:530:0x012d, B:532:0x0133, B:532:0x0133, B:532:0x0133, B:533:0x013d, B:533:0x013d, B:533:0x013d, B:535:0x0143, B:535:0x0143, B:535:0x0143, B:537:0x014b, B:537:0x014b, B:537:0x014b, B:538:0x014f, B:538:0x014f, B:538:0x014f, B:539:0x0153, B:539:0x0153, B:539:0x0153, B:541:0x0159, B:541:0x0159, B:541:0x0159, B:552:0x019f, B:552:0x019f, B:552:0x019f, B:576:0x0224, B:576:0x0224, B:576:0x0224, B:578:0x0230, B:578:0x0230, B:578:0x0230, B:579:0x0235, B:579:0x0235, B:579:0x0235, B:580:0x0255, B:580:0x0255, B:580:0x0255, B:585:0x026d, B:585:0x026d, B:585:0x026d, B:587:0x0287, B:587:0x0287, B:587:0x0287, B:591:0x0292, B:591:0x0292, B:591:0x0292, B:599:0x02ca, B:599:0x02ca, B:599:0x02ca, B:600:0x02ce, B:600:0x02ce, B:600:0x02ce, B:602:0x0305, B:602:0x0305, B:602:0x0305, B:603:0x030c, B:603:0x030c, B:603:0x030c, B:606:0x0316, B:606:0x0316, B:606:0x0316, B:613:0x03de, B:613:0x03de, B:613:0x03de, B:607:0x0376, B:607:0x0376, B:607:0x0376, B:609:0x0390, B:609:0x0390, B:609:0x0390, B:612:0x03cd, B:612:0x03cd, B:612:0x03cd, B:575:0x021d, B:575:0x021d, B:575:0x021d, B:574:0x021a, B:574:0x021a, B:574:0x021a, B:632:0x0414, B:632:0x0414, B:632:0x0414, B:631:0x0411, B:631:0x0411, B:631:0x0411, B:561:0x01af, B:561:0x01af, B:561:0x01af, B:563:0x01b3, B:563:0x01b3, B:563:0x01b3, B:564:0x01cd, B:564:0x01cd, B:564:0x01cd, B:571:0x0201, B:571:0x0201, B:571:0x0201, B:572:0x0210, B:572:0x0210, B:572:0x0210, B:573:0x0215, B:573:0x0215, B:573:0x0215, B:620:0x03ed, B:620:0x03ed, B:620:0x03ed, B:567:0x01e8, B:567:0x01e8, B:567:0x01e8, B:621:0x03f6, B:621:0x03f6, B:621:0x03f6, B:630:0x040d, B:630:0x040d, B:630:0x040d, B:473:0x001a, B:473:0x001a, B:473:0x001a, B:474:0x0024, B:474:0x0024, B:474:0x0024, B:476:0x002a, B:476:0x002a, B:476:0x002a, B:478:0x0036, B:478:0x0036, B:478:0x0036, B:479:0x0042, B:479:0x0042, B:479:0x0042, B:481:0x0048, B:481:0x0048, B:481:0x0048, B:483:0x0054, B:483:0x0054, B:483:0x0054, B:490:0x0061, B:490:0x0061, B:490:0x0061, B:494:0x006b, B:494:0x006b, B:494:0x006b, B:496:0x0073, B:496:0x0073, B:496:0x0073, B:499:0x007e, B:499:0x007e, B:499:0x007e, B:501:0x0086, B:501:0x0086, B:501:0x0086, B:506:0x0094, B:506:0x0094, B:506:0x0094, B:511:0x00a2, B:511:0x00a2, B:511:0x00a2, B:508:0x0099, B:508:0x0099, B:508:0x0099, B:509:0x009c, B:509:0x009c, B:509:0x009c, B:510:0x009f, B:510:0x009f, B:510:0x009f), top: B:657:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0099 A[Catch: IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, TryCatch #11 {IOException | RuntimeException | JSONException -> 0x0415, blocks: (B:469:0x0006, B:470:0x0010, B:470:0x0010, B:470:0x0010, B:472:0x0016, B:472:0x0016, B:472:0x0016, B:512:0x00a4, B:512:0x00a4, B:512:0x00a4, B:529:0x011a, B:529:0x011a, B:529:0x011a, B:530:0x012d, B:530:0x012d, B:530:0x012d, B:532:0x0133, B:532:0x0133, B:532:0x0133, B:533:0x013d, B:533:0x013d, B:533:0x013d, B:535:0x0143, B:535:0x0143, B:535:0x0143, B:537:0x014b, B:537:0x014b, B:537:0x014b, B:538:0x014f, B:538:0x014f, B:538:0x014f, B:539:0x0153, B:539:0x0153, B:539:0x0153, B:541:0x0159, B:541:0x0159, B:541:0x0159, B:552:0x019f, B:552:0x019f, B:552:0x019f, B:576:0x0224, B:576:0x0224, B:576:0x0224, B:578:0x0230, B:578:0x0230, B:578:0x0230, B:579:0x0235, B:579:0x0235, B:579:0x0235, B:580:0x0255, B:580:0x0255, B:580:0x0255, B:585:0x026d, B:585:0x026d, B:585:0x026d, B:587:0x0287, B:587:0x0287, B:587:0x0287, B:591:0x0292, B:591:0x0292, B:591:0x0292, B:599:0x02ca, B:599:0x02ca, B:599:0x02ca, B:600:0x02ce, B:600:0x02ce, B:600:0x02ce, B:602:0x0305, B:602:0x0305, B:602:0x0305, B:603:0x030c, B:603:0x030c, B:603:0x030c, B:606:0x0316, B:606:0x0316, B:606:0x0316, B:613:0x03de, B:613:0x03de, B:613:0x03de, B:607:0x0376, B:607:0x0376, B:607:0x0376, B:609:0x0390, B:609:0x0390, B:609:0x0390, B:612:0x03cd, B:612:0x03cd, B:612:0x03cd, B:575:0x021d, B:575:0x021d, B:575:0x021d, B:574:0x021a, B:574:0x021a, B:574:0x021a, B:632:0x0414, B:632:0x0414, B:632:0x0414, B:631:0x0411, B:631:0x0411, B:631:0x0411, B:561:0x01af, B:561:0x01af, B:561:0x01af, B:563:0x01b3, B:563:0x01b3, B:563:0x01b3, B:564:0x01cd, B:564:0x01cd, B:564:0x01cd, B:571:0x0201, B:571:0x0201, B:571:0x0201, B:572:0x0210, B:572:0x0210, B:572:0x0210, B:573:0x0215, B:573:0x0215, B:573:0x0215, B:620:0x03ed, B:620:0x03ed, B:620:0x03ed, B:567:0x01e8, B:567:0x01e8, B:567:0x01e8, B:621:0x03f6, B:621:0x03f6, B:621:0x03f6, B:630:0x040d, B:630:0x040d, B:630:0x040d, B:473:0x001a, B:473:0x001a, B:473:0x001a, B:474:0x0024, B:474:0x0024, B:474:0x0024, B:476:0x002a, B:476:0x002a, B:476:0x002a, B:478:0x0036, B:478:0x0036, B:478:0x0036, B:479:0x0042, B:479:0x0042, B:479:0x0042, B:481:0x0048, B:481:0x0048, B:481:0x0048, B:483:0x0054, B:483:0x0054, B:483:0x0054, B:490:0x0061, B:490:0x0061, B:490:0x0061, B:494:0x006b, B:494:0x006b, B:494:0x006b, B:496:0x0073, B:496:0x0073, B:496:0x0073, B:499:0x007e, B:499:0x007e, B:499:0x007e, B:501:0x0086, B:501:0x0086, B:501:0x0086, B:506:0x0094, B:506:0x0094, B:506:0x0094, B:511:0x00a2, B:511:0x00a2, B:511:0x00a2, B:508:0x0099, B:508:0x0099, B:508:0x0099, B:509:0x009c, B:509:0x009c, B:509:0x009c, B:510:0x009f, B:510:0x009f, B:510:0x009f), top: B:657:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:509:0x009c A[Catch: IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, TryCatch #11 {IOException | RuntimeException | JSONException -> 0x0415, blocks: (B:469:0x0006, B:470:0x0010, B:470:0x0010, B:470:0x0010, B:472:0x0016, B:472:0x0016, B:472:0x0016, B:512:0x00a4, B:512:0x00a4, B:512:0x00a4, B:529:0x011a, B:529:0x011a, B:529:0x011a, B:530:0x012d, B:530:0x012d, B:530:0x012d, B:532:0x0133, B:532:0x0133, B:532:0x0133, B:533:0x013d, B:533:0x013d, B:533:0x013d, B:535:0x0143, B:535:0x0143, B:535:0x0143, B:537:0x014b, B:537:0x014b, B:537:0x014b, B:538:0x014f, B:538:0x014f, B:538:0x014f, B:539:0x0153, B:539:0x0153, B:539:0x0153, B:541:0x0159, B:541:0x0159, B:541:0x0159, B:552:0x019f, B:552:0x019f, B:552:0x019f, B:576:0x0224, B:576:0x0224, B:576:0x0224, B:578:0x0230, B:578:0x0230, B:578:0x0230, B:579:0x0235, B:579:0x0235, B:579:0x0235, B:580:0x0255, B:580:0x0255, B:580:0x0255, B:585:0x026d, B:585:0x026d, B:585:0x026d, B:587:0x0287, B:587:0x0287, B:587:0x0287, B:591:0x0292, B:591:0x0292, B:591:0x0292, B:599:0x02ca, B:599:0x02ca, B:599:0x02ca, B:600:0x02ce, B:600:0x02ce, B:600:0x02ce, B:602:0x0305, B:602:0x0305, B:602:0x0305, B:603:0x030c, B:603:0x030c, B:603:0x030c, B:606:0x0316, B:606:0x0316, B:606:0x0316, B:613:0x03de, B:613:0x03de, B:613:0x03de, B:607:0x0376, B:607:0x0376, B:607:0x0376, B:609:0x0390, B:609:0x0390, B:609:0x0390, B:612:0x03cd, B:612:0x03cd, B:612:0x03cd, B:575:0x021d, B:575:0x021d, B:575:0x021d, B:574:0x021a, B:574:0x021a, B:574:0x021a, B:632:0x0414, B:632:0x0414, B:632:0x0414, B:631:0x0411, B:631:0x0411, B:631:0x0411, B:561:0x01af, B:561:0x01af, B:561:0x01af, B:563:0x01b3, B:563:0x01b3, B:563:0x01b3, B:564:0x01cd, B:564:0x01cd, B:564:0x01cd, B:571:0x0201, B:571:0x0201, B:571:0x0201, B:572:0x0210, B:572:0x0210, B:572:0x0210, B:573:0x0215, B:573:0x0215, B:573:0x0215, B:620:0x03ed, B:620:0x03ed, B:620:0x03ed, B:567:0x01e8, B:567:0x01e8, B:567:0x01e8, B:621:0x03f6, B:621:0x03f6, B:621:0x03f6, B:630:0x040d, B:630:0x040d, B:630:0x040d, B:473:0x001a, B:473:0x001a, B:473:0x001a, B:474:0x0024, B:474:0x0024, B:474:0x0024, B:476:0x002a, B:476:0x002a, B:476:0x002a, B:478:0x0036, B:478:0x0036, B:478:0x0036, B:479:0x0042, B:479:0x0042, B:479:0x0042, B:481:0x0048, B:481:0x0048, B:481:0x0048, B:483:0x0054, B:483:0x0054, B:483:0x0054, B:490:0x0061, B:490:0x0061, B:490:0x0061, B:494:0x006b, B:494:0x006b, B:494:0x006b, B:496:0x0073, B:496:0x0073, B:496:0x0073, B:499:0x007e, B:499:0x007e, B:499:0x007e, B:501:0x0086, B:501:0x0086, B:501:0x0086, B:506:0x0094, B:506:0x0094, B:506:0x0094, B:511:0x00a2, B:511:0x00a2, B:511:0x00a2, B:508:0x0099, B:508:0x0099, B:508:0x0099, B:509:0x009c, B:509:0x009c, B:509:0x009c, B:510:0x009f, B:510:0x009f, B:510:0x009f), top: B:657:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x00a2 A[Catch: IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, TryCatch #11 {IOException | RuntimeException | JSONException -> 0x0415, blocks: (B:469:0x0006, B:470:0x0010, B:470:0x0010, B:470:0x0010, B:472:0x0016, B:472:0x0016, B:472:0x0016, B:512:0x00a4, B:512:0x00a4, B:512:0x00a4, B:529:0x011a, B:529:0x011a, B:529:0x011a, B:530:0x012d, B:530:0x012d, B:530:0x012d, B:532:0x0133, B:532:0x0133, B:532:0x0133, B:533:0x013d, B:533:0x013d, B:533:0x013d, B:535:0x0143, B:535:0x0143, B:535:0x0143, B:537:0x014b, B:537:0x014b, B:537:0x014b, B:538:0x014f, B:538:0x014f, B:538:0x014f, B:539:0x0153, B:539:0x0153, B:539:0x0153, B:541:0x0159, B:541:0x0159, B:541:0x0159, B:552:0x019f, B:552:0x019f, B:552:0x019f, B:576:0x0224, B:576:0x0224, B:576:0x0224, B:578:0x0230, B:578:0x0230, B:578:0x0230, B:579:0x0235, B:579:0x0235, B:579:0x0235, B:580:0x0255, B:580:0x0255, B:580:0x0255, B:585:0x026d, B:585:0x026d, B:585:0x026d, B:587:0x0287, B:587:0x0287, B:587:0x0287, B:591:0x0292, B:591:0x0292, B:591:0x0292, B:599:0x02ca, B:599:0x02ca, B:599:0x02ca, B:600:0x02ce, B:600:0x02ce, B:600:0x02ce, B:602:0x0305, B:602:0x0305, B:602:0x0305, B:603:0x030c, B:603:0x030c, B:603:0x030c, B:606:0x0316, B:606:0x0316, B:606:0x0316, B:613:0x03de, B:613:0x03de, B:613:0x03de, B:607:0x0376, B:607:0x0376, B:607:0x0376, B:609:0x0390, B:609:0x0390, B:609:0x0390, B:612:0x03cd, B:612:0x03cd, B:612:0x03cd, B:575:0x021d, B:575:0x021d, B:575:0x021d, B:574:0x021a, B:574:0x021a, B:574:0x021a, B:632:0x0414, B:632:0x0414, B:632:0x0414, B:631:0x0411, B:631:0x0411, B:631:0x0411, B:561:0x01af, B:561:0x01af, B:561:0x01af, B:563:0x01b3, B:563:0x01b3, B:563:0x01b3, B:564:0x01cd, B:564:0x01cd, B:564:0x01cd, B:571:0x0201, B:571:0x0201, B:571:0x0201, B:572:0x0210, B:572:0x0210, B:572:0x0210, B:573:0x0215, B:573:0x0215, B:573:0x0215, B:620:0x03ed, B:620:0x03ed, B:620:0x03ed, B:567:0x01e8, B:567:0x01e8, B:567:0x01e8, B:621:0x03f6, B:621:0x03f6, B:621:0x03f6, B:630:0x040d, B:630:0x040d, B:630:0x040d, B:473:0x001a, B:473:0x001a, B:473:0x001a, B:474:0x0024, B:474:0x0024, B:474:0x0024, B:476:0x002a, B:476:0x002a, B:476:0x002a, B:478:0x0036, B:478:0x0036, B:478:0x0036, B:479:0x0042, B:479:0x0042, B:479:0x0042, B:481:0x0048, B:481:0x0048, B:481:0x0048, B:483:0x0054, B:483:0x0054, B:483:0x0054, B:490:0x0061, B:490:0x0061, B:490:0x0061, B:494:0x006b, B:494:0x006b, B:494:0x006b, B:496:0x0073, B:496:0x0073, B:496:0x0073, B:499:0x007e, B:499:0x007e, B:499:0x007e, B:501:0x0086, B:501:0x0086, B:501:0x0086, B:506:0x0094, B:506:0x0094, B:506:0x0094, B:511:0x00a2, B:511:0x00a2, B:511:0x00a2, B:508:0x0099, B:508:0x0099, B:508:0x0099, B:509:0x009c, B:509:0x009c, B:509:0x009c, B:510:0x009f, B:510:0x009f, B:510:0x009f), top: B:657:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0230 A[Catch: IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, IOException | RuntimeException | JSONException -> 0x0415, TryCatch #11 {IOException | RuntimeException | JSONException -> 0x0415, blocks: (B:469:0x0006, B:470:0x0010, B:470:0x0010, B:470:0x0010, B:472:0x0016, B:472:0x0016, B:472:0x0016, B:512:0x00a4, B:512:0x00a4, B:512:0x00a4, B:529:0x011a, B:529:0x011a, B:529:0x011a, B:530:0x012d, B:530:0x012d, B:530:0x012d, B:532:0x0133, B:532:0x0133, B:532:0x0133, B:533:0x013d, B:533:0x013d, B:533:0x013d, B:535:0x0143, B:535:0x0143, B:535:0x0143, B:537:0x014b, B:537:0x014b, B:537:0x014b, B:538:0x014f, B:538:0x014f, B:538:0x014f, B:539:0x0153, B:539:0x0153, B:539:0x0153, B:541:0x0159, B:541:0x0159, B:541:0x0159, B:552:0x019f, B:552:0x019f, B:552:0x019f, B:576:0x0224, B:576:0x0224, B:576:0x0224, B:578:0x0230, B:578:0x0230, B:578:0x0230, B:579:0x0235, B:579:0x0235, B:579:0x0235, B:580:0x0255, B:580:0x0255, B:580:0x0255, B:585:0x026d, B:585:0x026d, B:585:0x026d, B:587:0x0287, B:587:0x0287, B:587:0x0287, B:591:0x0292, B:591:0x0292, B:591:0x0292, B:599:0x02ca, B:599:0x02ca, B:599:0x02ca, B:600:0x02ce, B:600:0x02ce, B:600:0x02ce, B:602:0x0305, B:602:0x0305, B:602:0x0305, B:603:0x030c, B:603:0x030c, B:603:0x030c, B:606:0x0316, B:606:0x0316, B:606:0x0316, B:613:0x03de, B:613:0x03de, B:613:0x03de, B:607:0x0376, B:607:0x0376, B:607:0x0376, B:609:0x0390, B:609:0x0390, B:609:0x0390, B:612:0x03cd, B:612:0x03cd, B:612:0x03cd, B:575:0x021d, B:575:0x021d, B:575:0x021d, B:574:0x021a, B:574:0x021a, B:574:0x021a, B:632:0x0414, B:632:0x0414, B:632:0x0414, B:631:0x0411, B:631:0x0411, B:631:0x0411, B:561:0x01af, B:561:0x01af, B:561:0x01af, B:563:0x01b3, B:563:0x01b3, B:563:0x01b3, B:564:0x01cd, B:564:0x01cd, B:564:0x01cd, B:571:0x0201, B:571:0x0201, B:571:0x0201, B:572:0x0210, B:572:0x0210, B:572:0x0210, B:573:0x0215, B:573:0x0215, B:573:0x0215, B:620:0x03ed, B:620:0x03ed, B:620:0x03ed, B:567:0x01e8, B:567:0x01e8, B:567:0x01e8, B:621:0x03f6, B:621:0x03f6, B:621:0x03f6, B:630:0x040d, B:630:0x040d, B:630:0x040d, B:473:0x001a, B:473:0x001a, B:473:0x001a, B:474:0x0024, B:474:0x0024, B:474:0x0024, B:476:0x002a, B:476:0x002a, B:476:0x002a, B:478:0x0036, B:478:0x0036, B:478:0x0036, B:479:0x0042, B:479:0x0042, B:479:0x0042, B:481:0x0048, B:481:0x0048, B:481:0x0048, B:483:0x0054, B:483:0x0054, B:483:0x0054, B:490:0x0061, B:490:0x0061, B:490:0x0061, B:494:0x006b, B:494:0x006b, B:494:0x006b, B:496:0x0073, B:496:0x0073, B:496:0x0073, B:499:0x007e, B:499:0x007e, B:499:0x007e, B:501:0x0086, B:501:0x0086, B:501:0x0086, B:506:0x0094, B:506:0x0094, B:506:0x0094, B:511:0x00a2, B:511:0x00a2, B:511:0x00a2, B:508:0x0099, B:508:0x0099, B:508:0x0099, B:509:0x009c, B:509:0x009c, B:509:0x009c, B:510:0x009f, B:510:0x009f, B:510:0x009f), top: B:657:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(LAp lAp) throws SocketException, JSONException, InterruptedException {
        boolean z;
        MUR mur;
        Integer num;
        HttpURLConnection httpURLConnection;
        String str;
        MVF mvfA01;
        int i;
        MW1 mw1;
        int iIntValue;
        C56332fO c56332fOA0I;
        Boolean boolValueOf;
        String hostAddress;
        long jElapsedRealtime;
        boolean z2;
        String string;
        Enumeration<NetworkInterface> networkInterfaces;
        MUS mus = (MUS) lAp.A00;
        try {
            mur = mus.A01;
            ?? url = new URL(mur.A02);
            boolean z3 = false;
            try {
                networkInterfaces = NetworkInterface.getNetworkInterfaces();
            } catch (SocketException unused) {
                num = C0RG.A0N;
            }
            if (networkInterfaces == null) {
                num = C0RG.A0N;
            } else {
                Iterator it = Collections.list(networkInterfaces).iterator();
                boolean z4 = false;
                boolean z5 = false;
                while (it.hasNext()) {
                    try {
                        NetworkInterface networkInterface = (NetworkInterface) it.next();
                        if (networkInterface.isUp()) {
                            Iterator it2 = Collections.list(networkInterface.getInetAddresses()).iterator();
                            while (it2.hasNext()) {
                                InetAddress inetAddress = (InetAddress) it2.next();
                                if (!inetAddress.isLinkLocalAddress()) {
                                    if (inetAddress instanceof Inet6Address) {
                                        z5 = true;
                                    } else {
                                        z4 = true;
                                    }
                                }
                            }
                        }
                    } catch (SocketException unused2) {
                    }
                }
                if (z4 || z5) {
                    MUR mur2 = mus.A01;
                    if (mur2.A04) {
                        if (z4) {
                            String str2 = mur2.A00;
                            if (!str2.equals("")) {
                                try {
                                    InetAddress.getByName(str2).getHostAddress();
                                } catch (UnknownHostException unused3) {
                                    z4 = false;
                                }
                            }
                        }
                        if (z5) {
                            String str3 = mur2.A01;
                            if (!str3.equals("")) {
                                try {
                                    InetAddress.getByName(str3).getHostAddress();
                                } catch (UnknownHostException unused4) {
                                }
                            }
                            num = !z4 ? C0RG.A00 : C0RG.A0C;
                        }
                        num = !z4 ? C0RG.A01 : C0RG.A0Y;
                    } else {
                        z3 = z5;
                    }
                    if (z3) {
                        if (!z4) {
                        }
                    } else if (!z4) {
                    }
                } else {
                    num = C0RG.A0N;
                }
            }
            httpURLConnection = (HttpURLConnection) url.openConnection();
            url = 1;
        } catch (IOException | RuntimeException | JSONException e) {
            mus.A03.A00(e);
            z = false;
        }
        try {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setChunkedStreamingMode(0);
            C0F9.A01(httpURLConnection, -1318610755);
            Uri.Builder builderEncodedQuery = new Uri.Builder().encodedQuery(mur.A03);
            String strA00 = AbstractC36434HSp.A00(358);
            switch (num.intValue()) {
                case 0:
                    str = "dual";
                    break;
                case 1:
                    str = "ipv4";
                    break;
                case 2:
                    str = "ipv6";
                    break;
                case 3:
                    str = XplatRemoteAsset.UNKNOWN;
                    break;
                default:
                    str = "dns_failed";
                    break;
            }
            ?? A0A = AbstractC22356AkH.A0A(builderEncodedQuery, strA00, str);
            PrintWriter printWriter = new PrintWriter(C0F9.A01(httpURLConnection, 2056740567));
            try {
                try {
                    printWriter.print(A0A.getQuery());
                    printWriter.close();
                    BufferedReader bufferedReaderA0y = AbstractC44812L6r.A0y(C0F9.A00(httpURLConnection, -1880779888));
                    try {
                        A0A = AnonymousClass001.A0k();
                        while (true) {
                            String line = bufferedReaderA0y.readLine();
                            if (line == null) {
                                String string2 = A0A.toString();
                                bufferedReaderA0y.close();
                                httpURLConnection.disconnect();
                                JSONObject jSONObjectA18 = C18N.A18(string2);
                                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                                JSONArray jSONArray = jSONObjectA18.getJSONArray("uris_to_probe");
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    linkedHashSetA1B.add(jSONArray.getString(i2));
                                }
                                if (linkedHashSetA1B.isEmpty()) {
                                    throw AnonymousClass001.A0L("IP used for probing did not produce any hostnames to probe.");
                                }
                                String string3 = jSONObjectA18.has("spsid") ? jSONObjectA18.getString("spsid") : "";
                                Iterator it3 = linkedHashSetA1B.iterator();
                                while (it3.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it3);
                                    if (mus instanceof Lw0) {
                                        IOException iOException = null;
                                        try {
                                            try {
                                                hostAddress = InetAddress.getByName(strA0h).getHostAddress();
                                                String strA0Z = "";
                                                if (string3 != null) {
                                                    try {
                                                        if (!string3.isEmpty()) {
                                                            strA0Z = AbstractC10760Rg.A0Z("/?_nc_spsid=", string3);
                                                        }
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        iOException = e;
                                                        jElapsedRealtime = -1;
                                                        mus.A03.A00(e);
                                                        Integer num2 = C0RG.A00;
                                                        String strA0h2 = AbstractC10760Rg.A0h(hostAddress, ":", 443);
                                                        if (iOException != null) {
                                                        }
                                                        mw1 = new MW1();
                                                        mw1.A06 = num2;
                                                        mw1.A05 = num2;
                                                        mw1.A09 = strA0h2;
                                                        mw1.A0A = strA0h;
                                                        mw1.A0B = z2;
                                                        mw1.A07 = string;
                                                        mw1.A08 = null;
                                                        mw1.A04 = (int) jElapsedRealtime;
                                                        mw1.A02 = System.currentTimeMillis();
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C3JJ c3jj = mus.A03;
                                                        int i3 = mus.A00;
                                                        C3Cb c3Cb = c3jj.A00;
                                                        C1OD c1od = C1OD.A02;
                                                        iIntValue = mw1.A06.intValue();
                                                        if (iIntValue == 0) {
                                                        }
                                                    }
                                                }
                                                HttpURLConnection httpURLConnection2 = (HttpURLConnection) AbstractC44812L6r.A17(AbstractC10760Rg.A0k("https://", strA0h, strA0Z));
                                                try {
                                                    httpURLConnection2.setRequestProperty("FB-Sonar-Prober-Type", TraceFieldType.RTT);
                                                    C0F9.A02(httpURLConnection2, 781894254);
                                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                    httpURLConnection2.getResponseCode();
                                                    jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                                    httpURLConnection2.disconnect();
                                                } catch (IOException e3) {
                                                    e = e3;
                                                    iOException = e;
                                                    if (httpURLConnection2 != null) {
                                                        httpURLConnection2.disconnect();
                                                    }
                                                    jElapsedRealtime = -1;
                                                    mus.A03.A00(e);
                                                    Integer num22 = C0RG.A00;
                                                    String strA0h22 = AbstractC10760Rg.A0h(hostAddress, ":", 443);
                                                    if (iOException != null) {
                                                    }
                                                    mw1 = new MW1();
                                                    mw1.A06 = num22;
                                                    mw1.A05 = num22;
                                                    mw1.A09 = strA0h22;
                                                    mw1.A0A = strA0h;
                                                    mw1.A0B = z2;
                                                    mw1.A07 = string;
                                                    mw1.A08 = null;
                                                    mw1.A04 = (int) jElapsedRealtime;
                                                    mw1.A02 = System.currentTimeMillis();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C3JJ c3jj2 = mus.A03;
                                                    int i32 = mus.A00;
                                                    C3Cb c3Cb2 = c3jj2.A00;
                                                    C1OD c1od2 = C1OD.A02;
                                                    iIntValue = mw1.A06.intValue();
                                                    if (iIntValue == 0) {
                                                    }
                                                } catch (Throwable th) {
                                                    if (httpURLConnection2 == null) {
                                                        throw th;
                                                    }
                                                    httpURLConnection2.disconnect();
                                                    throw th;
                                                }
                                            } catch (IOException e4) {
                                                e = e4;
                                                hostAddress = null;
                                            }
                                            Integer num222 = C0RG.A00;
                                            String strA0h222 = AbstractC10760Rg.A0h(hostAddress, ":", 443);
                                            if (iOException != null) {
                                                z2 = true;
                                                string = iOException.toString();
                                            } else {
                                                z2 = false;
                                                string = null;
                                            }
                                            mw1 = new MW1();
                                            mw1.A06 = num222;
                                            mw1.A05 = num222;
                                            mw1.A09 = strA0h222;
                                            mw1.A0A = strA0h;
                                            mw1.A0B = z2;
                                            mw1.A07 = string;
                                            mw1.A08 = null;
                                            mw1.A04 = (int) jElapsedRealtime;
                                            mw1.A02 = System.currentTimeMillis();
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    } else {
                                        if (mus instanceof Lw2) {
                                            Lw2 lw2 = (Lw2) mus;
                                            byte[] bArr = new byte[lw2.A00];
                                            ((Lw3) lw2).A01.nextBytes(bArr);
                                            mvfA01 = lw2.A01(C0RG.A01, strA0h, lw2.A01, string3, bArr);
                                        } else {
                                            Lw1 lw1 = (Lw1) mus;
                                            mvfA01 = lw1.A01(C0RG.A00, strA0h, lw1.A00, string3, null);
                                        }
                                        C48347Mzk c48347Mzk = new C48347Mzk();
                                        c48347Mzk.A01 = new C22I();
                                        c48347Mzk.A00 = 0L;
                                        c48347Mzk.A02 = mvfA01;
                                        int iIntValue2 = mvfA01.A01.intValue();
                                        if (iIntValue2 == 0) {
                                            i = 31;
                                        } else {
                                            if (iIntValue2 != 1) {
                                                throw AbstractC44814L6t.A0s("Unsupported speed test direction: ", "DOWNLOAD");
                                            }
                                            i = 30;
                                        }
                                        new FutureTask(new L7R(mvfA01, c48347Mzk, i)).run();
                                        C22I c22i = c48347Mzk.A01;
                                        try {
                                            c22i.A01.await();
                                        } catch (InterruptedException unused5) {
                                        }
                                        mw1 = (MW1) c22i.A00;
                                    }
                                    C3JJ c3jj22 = mus.A03;
                                    int i322 = mus.A00;
                                    C3Cb c3Cb22 = c3jj22.A00;
                                    C1OD c1od22 = C1OD.A02;
                                    iIntValue = mw1.A06.intValue();
                                    if (iIntValue == 0) {
                                        c56332fOA0I = ECF.A0I(AbstractC93734aB.A0K(c1od22, (InterfaceC12540aG) c3Cb22.A01.get(), "async_tcp_probe_latency"), 10);
                                        if (C0JZ.A00(c56332fOA0I)) {
                                            c56332fOA0I.A0B(C18M.A00(239), C18N.A0l(i322));
                                            c56332fOA0I.A0C("hostname", mw1.A0A);
                                            c56332fOA0I.A0A("is_err", Boolean.valueOf(mw1.A0B));
                                            c56332fOA0I.A0C("spsid", string3);
                                            c56332fOA0I.A0B(AbstractC93724aA.A00(133), Long.valueOf(mw1.A02));
                                            c56332fOA0I.A0C("host_ip_address", mw1.A09);
                                            String str4 = mw1.A07;
                                            c56332fOA0I.A0C("err_msg", str4 != null ? str4 : "");
                                            c56332fOA0I.A0B(TraceFieldType.TTFB, Long.valueOf(mw1.A04));
                                            c56332fOA0I.Beo();
                                        }
                                    } else if (iIntValue == 1) {
                                        c56332fOA0I = ECF.A0I(AbstractC93734aB.A0K(c1od22, (InterfaceC12540aG) c3Cb22.A01.get(), "async_tcp_probe_bandwidth"), 9);
                                        if (C0JZ.A00(c56332fOA0I)) {
                                            long j = mw1.A05 == C0RG.A01 ? 0L : 1L;
                                            InterfaceC90164Io interfaceC90164Io = c3Cb22.A00;
                                            boolean zA1X = C18N.A1X(interfaceC90164Io, 2342154243283749819L);
                                            int i4 = Calendar.getInstance().get(11);
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
                                            int iA03 = C18N.A03(mobileConfigUnsafeContext, 36592709046699058L);
                                            int iA032 = C18N.A03(mobileConfigUnsafeContext, 36592709046633521L);
                                            if (iA03 == -1 || iA032 == -1) {
                                                boolValueOf = null;
                                            } else if (i4 >= iA03) {
                                                boolean z6 = i4 <= iA032;
                                                boolValueOf = Boolean.valueOf(z6);
                                            }
                                            c56332fOA0I.A0B(C18M.A00(239), C18N.A0l(i322));
                                            c56332fOA0I.A0B("probe_mode", 100L);
                                            c56332fOA0I.A0A("random_order", false);
                                            c56332fOA0I.A0B("bandwidth_direction", Long.valueOf(j));
                                            boolean z7 = mw1.A0B;
                                            c56332fOA0I.A0A("is_err", Boolean.valueOf(z7));
                                            c56332fOA0I.A0B("bandwidth", z7 ? null : new Long(mw1.A04));
                                            String str5 = mw1.A07;
                                            c56332fOA0I.A0C("err_msg", str5 != null ? str5 : "");
                                            c56332fOA0I.A0C("hostname", mw1.A0A);
                                            c56332fOA0I.A0C("timezone", Calendar.getInstance().getTimeZone().getID());
                                            c56332fOA0I.A0A("is_peak_hour_probing_enabled", Boolean.valueOf(zA1X));
                                            c56332fOA0I.A0A("is_probe_during_peak_hour", boolValueOf);
                                            c56332fOA0I.A0C("spsid", string3);
                                            c56332fOA0I.A0C("host_ip_address", mw1.A09);
                                            c56332fOA0I.A0B("connection_time", Long.valueOf(mw1.A00));
                                            c56332fOA0I.A0B("total_client_time", Long.valueOf(mw1.A03));
                                            c56332fOA0I.A0B("server_side_rtt", Long.valueOf(mw1.A01));
                                            c56332fOA0I.A0C("err_phase", mw1.A08);
                                            c56332fOA0I.Beo();
                                        }
                                    }
                                }
                                z = true;
                                return Boolean.valueOf(z);
                            }
                            A0A.append(line);
                        }
                    } catch (Throwable th3) {
                        bufferedReaderA0y.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(A0A, th4);
                    throw A0A;
                }
            } catch (Throwable th5) {
                printWriter.close();
                throw th5;
            }
        } catch (Throwable th6) {
            httpURLConnection.disconnect();
            throw th6;
        }
    }

    public static Object A02(LAp lAp) {
        List listA0t;
        List listA0t2;
        String line1Number;
        ImmutableList immutableListCopyOf;
        C48690NKr c48690NKr;
        int iCheckCallingOrSelfPermission;
        NN4 nn4 = (NN4) lAp.A00;
        C46758MOm c46758MOm = nn4.A02;
        try {
            Account[] accountsByType = AccountManager.get(c46758MOm.A00).getAccountsByType("com.google");
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            if (accountsByType != null) {
                for (Account account : accountsByType) {
                    if (C18O.A1V(account.name, Patterns.EMAIL_ADDRESS)) {
                        builderA0x.add((Object) account.name);
                    }
                }
            }
            listA0t = builderA0x.build();
        } catch (Exception unused) {
            listA0t = AnonymousClass001.A0t();
        }
        Iterator it = listA0t.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            DeviceOwnerData deviceOwnerData = nn4.A09;
            Preconditions.checkNotNull(deviceOwnerData);
            deviceOwnerData.A03(strA0h);
        }
        listA0t.size();
        try {
            Account[] accounts = AccountManager.get(c46758MOm.A00).getAccounts();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            if (accounts != null) {
                for (Account account2 : accounts) {
                    if (C18O.A1V(account2.name, Patterns.EMAIL_ADDRESS)) {
                        builderA0x2.add((Object) account2.name);
                    }
                }
            }
            listA0t2 = builderA0x2.build();
        } catch (Exception unused2) {
            listA0t2 = AnonymousClass001.A0t();
        }
        Iterator it2 = listA0t2.iterator();
        while (it2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(it2);
            DeviceOwnerData deviceOwnerData2 = nn4.A09;
            Preconditions.checkNotNull(deviceOwnerData2);
            deviceOwnerData2.A03(strA0h2);
        }
        listA0t2.size();
        Object systemService = c46758MOm.A00.getSystemService("phone");
        try {
            Preconditions.checkNotNull(systemService);
            line1Number = ((TelephonyManager) systemService).getLine1Number();
        } catch (Exception unused3) {
            line1Number = null;
        }
        NN4.A03(nn4, line1Number);
        try {
            c48690NKr = nn4.A03;
            iCheckCallingOrSelfPermission = c48690NKr.A01.checkCallingOrSelfPermission("android.permission.READ_CONTACTS");
        } catch (Exception unused4) {
        }
        if (iCheckCallingOrSelfPermission != 0) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Permission not granted: ", iCheckCallingOrSelfPermission));
        }
        Cursor cursorA01 = null;
        try {
            cursorA01 = C09J.A01(c48690NKr.A00, Uri.withAppendedPath(ContactsContract.Profile.CONTENT_URI, "data"), "mimetype = ? OR mimetype = ? OR mimetype = ? OR mimetype = ?", "is_primary DESC", C48690NKr.A05, C48690NKr.A06, 259756571);
            DeviceOwnerData deviceOwnerDataA00 = C48690NKr.A00(cursorA01, c48690NKr);
            if (cursorA01 != null) {
                cursorA01.close();
            }
            NN4.A02(deviceOwnerDataA00, nn4);
            DeviceOwnerData deviceOwnerData3 = new DeviceOwnerData();
            try {
                DeviceOwnerData deviceOwnerData4 = nn4.A09;
                Preconditions.checkNotNull(deviceOwnerData4);
                C4GG it3 = deviceOwnerData4.A00().iterator();
                while (it3.hasNext()) {
                    ArrayList arrayListA01 = C48690NKr.A01(ContactsContract.Data.CONTENT_URI, nn4.A03, "data1 LIKE ? AND mimetype = ?", new String[]{"contact_id"}, new String[]{AnonymousClass001.A0h(it3), "vnd.android.cursor.item/email_v2"});
                    Iterator it4 = arrayListA01.iterator();
                    while (it4.hasNext()) {
                        deviceOwnerData3.A02((DeviceOwnerData) it4.next());
                    }
                    arrayListA01.size();
                }
            } catch (Exception unused5) {
            }
            try {
                DeviceOwnerData deviceOwnerData5 = nn4.A09;
                Preconditions.checkNotNull(deviceOwnerData5);
                synchronized (deviceOwnerData5) {
                    immutableListCopyOf = ImmutableList.copyOf((Collection) deviceOwnerData5.A05);
                }
                C4GG it5 = immutableListCopyOf.iterator();
                while (it5.hasNext()) {
                    Iterator it6 = C48690NKr.A01(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(AnonymousClass001.A0h(it5))), nn4.A03, null, new String[]{"_id"}, null).iterator();
                    while (it6.hasNext()) {
                        deviceOwnerData3.A02((DeviceOwnerData) it6.next());
                    }
                }
            } catch (Exception unused6) {
            }
            NN4.A02(deviceOwnerData3, nn4);
            DeviceOwnerData deviceOwnerData6 = nn4.A09;
            Preconditions.checkNotNull(deviceOwnerData6);
            if (AbstractC29281Ij.A09(deviceOwnerData6.A01())) {
                DeviceOwnerData deviceOwnerData7 = nn4.A09;
                Preconditions.checkNotNull(deviceOwnerData7);
                deviceOwnerData7.A04(nn4.A07);
            }
            return nn4.A09;
        } catch (Throwable th) {
            if (cursorA01 == null) {
                throw th;
            }
            cursorA01.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(LAp lAp) {
        boolean z;
        NFG nfg = (NFG) lAp.A00;
        if (AbstractC36437HSs.A15() == Thread.currentThread()) {
            throw AnonymousClass001.A0P("Cannot block UI thread when waiting for service call.");
        }
        C60002nv c60002nv = nfg.A04;
        if (c60002nv.A00().A05) {
            z = c60002nv.A01(1);
        }
        boolean zA01 = false;
        if (z) {
            synchronized (nfg) {
                int componentEnabledSetting = nfg.A03.getComponentEnabledSetting(nfg.A00);
                if (componentEnabledSetting != 0) {
                    SharedPreferences sharedPreferences = nfg.A02;
                    long j = sharedPreferences.getLong("/is_managed_app_cache/is_managed_app_last_check", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (j > jCurrentTimeMillis) {
                        sharedPreferences.edit().putLong("/is_managed_app_cache/is_managed_app_last_check", jCurrentTimeMillis).apply();
                    } else {
                        if (jCurrentTimeMillis > j + (nfg.A04.A01(9) ? NFG.A07 : NFG.A06)) {
                            zA01 = nfg.A01();
                        }
                    }
                    zA01 = AbstractC165627oS.A1V(componentEnabledSetting);
                } else {
                    zA01 = nfg.A01();
                }
            }
        }
        return Boolean.valueOf(zA01);
    }

    public static Object A04(LAp lAp) {
        C48132MuK c48132MuK = new C48132MuK();
        C48133MuL c48133MuL = (C48133MuL) lAp.A00;
        ListenableFuture listenableFuture = c48133MuL.A04;
        c48132MuK.A04 = !listenableFuture.isCancelled() ? (List) listenableFuture.get() : C24750yX.A07(C48179MvP.A07);
        ListenableFuture listenableFuture2 = c48133MuL.A02;
        c48132MuK.A03 = !listenableFuture2.isCancelled() ? (List) listenableFuture2.get() : C24750yX.A07(C48179MvP.A07);
        ListenableFuture listenableFuture3 = c48133MuL.A00;
        c48132MuK.A00 = !listenableFuture3.isCancelled() ? (C48121Mu6) listenableFuture3.get() : C48121Mu6.A04;
        ListenableFuture listenableFuture4 = c48133MuL.A01;
        c48132MuK.A01 = !listenableFuture4.isCancelled() ? (C48121Mu6) listenableFuture4.get() : C48121Mu6.A04;
        ListenableFuture listenableFuture5 = c48133MuL.A03;
        c48132MuK.A02 = !listenableFuture5.isCancelled() ? (C48121Mu6) listenableFuture5.get() : C48121Mu6.A04;
        return c48132MuK;
    }

    public static Object A05(LAp lAp) {
        OGJ ogj = (OGJ) lAp.A00;
        ogj.A02.set(true);
        try {
            AbstractC13400bm.A00(10, -178340097);
            try {
                LLu lLu = ogj.A04;
                int i = 0;
                for (L7H l7h : lLu.A00) {
                    if (!(l7h instanceof M8F)) {
                        throw AnonymousClass001.A0p();
                    }
                    InterfaceC50560OYp interfaceC50560OYp = ((M8F) l7h).A09;
                    if (interfaceC50560OYp != null && interfaceC50560OYp.DNA(lLu)) {
                        i++;
                    }
                }
                try {
                    lLu.A01.tryAcquire(i, 5L, TimeUnit.SECONDS);
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
            } catch (AbstractC11270Tp e) {
                if (!ogj.A01.get()) {
                    throw e;
                }
            }
            Binder.flushPendingCommands();
            return null;
        } finally {
        }
    }

    public static Object A06(LAp lAp) throws IOException {
        PartialNuxCameraFragment partialNuxCameraFragment = (PartialNuxCameraFragment) lAp.A00;
        Bitmap bitmap = partialNuxCameraFragment.A00;
        AnonymousClass066.A00(bitmap);
        File fileA08 = partialNuxCameraFragment.A0U.A08(C0RG.A00, "orca-image-", ".jpg");
        try {
            AnonymousClass066.A00(fileA08);
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA08);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStreamA0b);
                fileOutputStreamA0b.close();
            } catch (Throwable th) {
                fileOutputStreamA0b.close();
                throw th;
            }
        } catch (IOException e) {
            ECH.A1T(ECF.A10(partialNuxCameraFragment.A0Y), 2132023194);
            C18N.A0I(partialNuxCameraFragment.A0W).softReport("partial_nux_camera_error_creating_file", AbstractC36434HSp.A00(84), e);
        }
        AnonymousClass066.A00(fileA08);
        return Uri.fromFile(fileA08);
    }

    public static Object A07(LAp lAp) {
        PaymentPhaseWrapper paymentPhaseWrapper;
        C48698NLi c48698NLi = (C48698NLi) lAp.A00;
        if (c48698NLi.A04.isEmpty()) {
            paymentPhaseWrapper = null;
        } else {
            C4GG it = c48698NLi.A04.iterator();
            paymentPhaseWrapper = (PaymentPhaseWrapper) it.next();
            c48698NLi.A04 = ImmutableList.copyOf(it);
        }
        PaymentPhaseActivity paymentPhaseActivity = (PaymentPhaseActivity) c48698NLi.A01;
        paymentPhaseActivity.A02.setVisibility(0);
        paymentPhaseActivity.A01.setVisibility(8);
        paymentPhaseActivity.A04.setVisibility(8);
        PaymentsTitleBarViewStub paymentsTitleBarViewStub = paymentPhaseActivity.A09;
        if (paymentsTitleBarViewStub != null) {
            InterfaceC50571OZg interfaceC50571OZg = paymentsTitleBarViewStub.A06;
            if (interfaceC50571OZg instanceof OX6) {
                ((OX6) interfaceC50571OZg).BSb();
            }
        }
        return c48698NLi.A03.Ci6(paymentPhaseWrapper);
    }

    public OperationResult A08() {
        C273518x c273518x = C273518x.A00;
        OperationResult operationResultBQf = ((InterfaceC50588Ob4) C273518x.A01(196620)).BQf((C1NL) this.A00);
        C24750yX.A0L(operationResultBQf, "handleOperation(...)");
        return operationResultBQf;
    }

    /* JADX WARN: Removed duplicated region for block: B:437:0x0334  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object call() throws UnknownHostException {
        boolean z;
        switch (this.f2681$t) {
            case 0:
                return A05(this);
            case 1:
                return Integer.valueOf(C4t4.A00(((C103654sz) this.A00).A00, AbstractC93724aA.A00(1421)));
            case 2:
                return Integer.valueOf(InterfaceC50569OZe.A00());
            case 3:
                InterfaceC50561OYr interfaceC50561OYr = ((NG9) this.A00).A0K;
                if (interfaceC50561OYr != null) {
                    return interfaceC50561OYr.getParentFragmentManager();
                }
                return null;
            case 4:
            case 5:
                MQ4 mq4 = (MQ4) this.A00;
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Cursor cursorQuery = AbstractC44812L6r.A0B(mq4.A01).query("tabs_table", new String[]{"tab_id", "tab_url", "tab_title", "tracking_codes", "created_timestamp", "last_accessed_timestamp", "parent_tab_id", "parent_tab_url", "business_name", "business_image_url", "tab_type", "is_business_verified"}, null, null, null, null, AbstractC10760Rg.A0Z("last_accessed_timestamp", " ASC"));
                    try {
                        int columnIndex = cursorQuery.getColumnIndex("tab_id");
                        int columnIndex2 = cursorQuery.getColumnIndex("tab_url");
                        int columnIndex3 = cursorQuery.getColumnIndex("tab_title");
                        int columnIndex4 = cursorQuery.getColumnIndex("tracking_codes");
                        int columnIndex5 = cursorQuery.getColumnIndex("created_timestamp");
                        int columnIndex6 = cursorQuery.getColumnIndex("last_accessed_timestamp");
                        int columnIndex7 = cursorQuery.getColumnIndex("parent_tab_id");
                        int columnIndex8 = cursorQuery.getColumnIndex("parent_tab_url");
                        int columnIndex9 = cursorQuery.getColumnIndex("business_name");
                        int columnIndex10 = cursorQuery.getColumnIndex("business_image_url");
                        int columnIndex11 = cursorQuery.getColumnIndex("tab_type");
                        int columnIndex12 = cursorQuery.getColumnIndex("is_business_verified");
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndex);
                            String string2 = cursorQuery.getString(columnIndex2);
                            String string3 = cursorQuery.getString(columnIndex3);
                            String string4 = cursorQuery.getString(columnIndex4);
                            long j = cursorQuery.getLong(columnIndex5);
                            long j2 = cursorQuery.getLong(columnIndex6);
                            String string5 = cursorQuery.getString(columnIndex7);
                            String string6 = cursorQuery.getString(columnIndex8);
                            String string7 = cursorQuery.getString(columnIndex9);
                            String string8 = cursorQuery.getString(columnIndex10);
                            boolean zA1T = !cursorQuery.isNull(columnIndex12) ? C18O.A1T(cursorQuery.getInt(columnIndex12)) : false;
                            int i = cursorQuery.isNull(columnIndex11) ? 0 : cursorQuery.getInt(columnIndex11);
                            if (string != null && string2 != null && string3 != null) {
                                if (string4 == null) {
                                    string4 = "";
                                }
                                if (string5 == null) {
                                    string5 = "";
                                }
                                if (string6 == null) {
                                    string6 = "";
                                }
                                if (string7 == null) {
                                    string7 = "";
                                }
                                if (string8 == null) {
                                    string8 = "";
                                }
                                arrayListA0t.add(new C46113Lqe(string, string2, string3, string4, string5, string6, string7, string8, i, j, j2, zA1T, false));
                            }
                        }
                        cursorQuery.close();
                        return arrayListA0t;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(cursorQuery, th);
                            throw th2;
                        }
                    }
                } catch (SQLiteException | IllegalStateException e) {
                    C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error reading from Tabs database", e);
                    List listEmptyList = Collections.emptyList();
                    C24750yX.A0C(listEmptyList);
                    return listEmptyList;
                }
            case 6:
                C48699NLj c48699NLj = (C48699NLj) this.A00;
                c48699NLj.A02(c48699NLj.A01());
                return C50220OHg.A00(AbstractC44812L6r.A1A(c48699NLj).stream(), C50369OPa.A00);
            case 7:
                C48699NLj c48699NLj2 = (C48699NLj) this.A00;
                c48699NLj2.A02(c48699NLj2.A01());
                return AnonymousClass001.A0v(AbstractC44812L6r.A1A(c48699NLj2));
            case 8:
                return ((C48699NLj) this.A00).A01();
            case 9:
                return A04(this);
            case 10:
                return A02(this);
            case 11:
                AbstractC47460MiU.A00(((Fragment) this.A00).requireContext(), "msgr_android_access_library_caa_aymh_fetch_ig_android_active_access_token", "content_provider", C1F0.A00(new Object[]{EnumC1081956b.A09}), C1F0.A00(new Object[]{EnumC1082056c.A05}));
                return null;
            case 12:
                return A03(this);
            case 13:
                ((NjO) AbstractC165617oR.A0o(this.A00)).A2P(null, false);
                return OperationResult.A00;
            case 14:
                return A06(this);
            case 15:
                return A01(this);
            case 16:
                FragmentActivity activity = ((Fragment) this.A00).getActivity();
                AnonymousClass066.A00(activity);
                return C48183MvU.A00(activity);
            case 17:
                AppUpdatePreferenceFragment appUpdatePreferenceFragment = (AppUpdatePreferenceFragment) this.A00;
                C28051Cd c28051Cd = AppUpdatePreferenceFragment.A08;
                return appUpdatePreferenceFragment.A04.A02.A03();
            case 18:
                return A07(this);
            case 19:
                C48698NLi c48698NLi = (C48698NLi) this.A00;
                ((PaymentPhaseActivity) c48698NLi.A01).A03.setVisibility(0);
                return c48698NLi.A03.CJm(c48698NLi.A04);
            case 20:
                return A08();
            case 21:
                C0M4 c0m4 = ((C8BE) this.A00).A00.A00;
                long jNow = ((C0Js) c0m4.get()).now();
                try {
                    C78343kV.A03.A05("NetworkConnectivityDnsResolver", AbstractC10760Rg.A11("Starting DNS query of ", "messenger.com", " with timeout of ", "ms", LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT), C18N.A1Z());
                    InetAddress.getByName("messenger.com");
                    return String.valueOf(((C0Js) c0m4.get()).now() - jNow);
                } catch (SecurityException unused) {
                    return ECE.A00(676);
                } catch (UnknownHostException unused2) {
                    return "unknown_host";
                }
            case 22:
                Activity activityA0s = ((C46447M1v) this.A00).A0s();
                if (activityA0s == null) {
                    return null;
                }
                Window window = activityA0s.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                View decorView = window.getDecorView();
                int width = ((ViewGroup.LayoutParams) attributes).width;
                if (width < 0) {
                    width = decorView.getWidth();
                }
                int height = ((ViewGroup.LayoutParams) attributes).height;
                if (height < 0) {
                    height = decorView.getHeight();
                }
                int i2 = attributes.x;
                int i3 = attributes.y;
                return new Rect(i2, i3, i2 + width, i3 + height);
            case 23:
                int[] iArr = new int[2];
                View view = ((NMM) this.A00).A00;
                view.getLocationOnScreen(iArr);
                int i4 = iArr[0];
                return new Rect(i4, iArr[1], view.getWidth() + i4, iArr[1] + view.getHeight());
            case 24:
                return Float.valueOf(AbstractC36438HSt.A05(((C46447M1v) this.A00).A00()));
            case 25:
                return Float.valueOf(AbstractC165617oR.A0A(((C46447M1v) this.A00).A00()).fontScale);
            case 26:
                View view2 = ((NMM) this.A00).A00;
                if (view2.getClass() == View.class && view2.getBackground() == null) {
                    z = true;
                    if (view2.getForeground() != null) {
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 27:
                return ((NMM) this.A00).A00.getResources().getConfiguration().locale.toString();
            case 28:
                WindowManager windowManager = (WindowManager) ((C46447M1v) this.A00).A00().getSystemService("window");
                if (windowManager == null) {
                    return null;
                }
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                return point;
            case 29:
                Activity activityA0s2 = ((C46447M1v) this.A00).A0s();
                if (activityA0s2 == null) {
                    return null;
                }
                Rect rect = new Rect();
                AbstractC22355AkG.A0B(activityA0s2).getWindowVisibleDisplayFrame(rect);
                return rect;
            case 30:
                View view3 = ((NMM) this.A00).A00;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view3.getWidth(), view3.getHeight(), Bitmap.Config.ARGB_8888);
                view3.draw(new Canvas(bitmapCreateBitmap));
                return bitmapCreateBitmap;
            case 31:
                return ((C46449M1x) this.A00).A03();
            case 32:
                return ((C46449M1x) this.A00).A01();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((C46445M1t) this.A00).A01();
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return null;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 44:
                return C18N.A0g();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C19510oB.A01();
        }
    }
}
