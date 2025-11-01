package org.webrtc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.webrtc.NetworkChangeDetector;
import org.webrtc.NetworkMonitor;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC185858on;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C03L;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C185868oo;
import p000X.C186688qS;
import p000X.C18960nH;
import p000X.C1CO;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public class NetworkMonitorAutoDetect extends BroadcastReceiver implements NetworkChangeDetector {
    public static final long INVALID_NET_ID = -1;
    public static final String TAG = "NetworkMonitorAutoDetect";
    public static boolean includeWifiDirect;
    public final ConnectivityManager.NetworkCallback allNetworkCallback;
    public final Set availableNetworks;
    public NetworkChangeDetector.ConnectionType connectionType;
    public ConnectivityManagerDelegate connectivityManagerDelegate;
    public final Context context;
    public final IntentFilter intentFilter;
    public boolean isRegistered;
    public final ConnectivityManager.NetworkCallback mobileNetworkCallback;
    public final NetworkChangeDetector.Observer observer;
    public WifiDirectManagerDelegate wifiDirectManagerDelegate;
    public WifiManagerDelegate wifiManagerDelegate;
    public String wifiSSID;

    public class NetworkState {
        public final boolean connected;
        public final int subtype;
        public final int type;
        public final int underlyingNetworkSubtypeForVpn;
        public final int underlyingNetworkTypeForVpn;

        public NetworkState(boolean z, int i, int i2, int i3, int i4) {
            this.connected = z;
            this.type = i;
            this.subtype = i2;
            this.underlyingNetworkTypeForVpn = i3;
            this.underlyingNetworkSubtypeForVpn = i4;
        }

        public int getNetworkSubType() {
            return this.subtype;
        }

        public int getNetworkType() {
            return this.type;
        }

        public int getUnderlyingNetworkSubtypeForVpn() {
            return this.underlyingNetworkSubtypeForVpn;
        }

        public int getUnderlyingNetworkTypeForVpn() {
            return this.underlyingNetworkTypeForVpn;
        }

        public boolean isConnected() {
            return this.connected;
        }
    }

    public class SimpleNetworkCallback extends ConnectivityManager.NetworkCallback {
        public final Set availableNetworks;

        public SimpleNetworkCallback(Set set) {
            this.availableNetworks = set;
        }

        private void onNetworkChanged(Network network) {
            NetworkChangeDetector.NetworkInformation networkInformationNetworkToInfo = NetworkMonitorAutoDetect.this.connectivityManagerDelegate.networkToInfo(network);
            if (networkInformationNetworkToInfo != null) {
                NetworkMonitorAutoDetect.this.observer.onNetworkConnect(networkInformationNetworkToInfo);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Logging.m493d(NetworkMonitorAutoDetect.TAG, AbstractC10760Rg.A0u("Network handle: ", " becomes available: ", network.toString(), network.getNetworkHandle()));
            synchronized (this.availableNetworks) {
                this.availableNetworks.add(network);
            }
            onNetworkChanged(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            Logging.m493d(NetworkMonitorAutoDetect.TAG, AbstractC10760Rg.A0u("handle: ", " capabilities changed: ", networkCapabilities.toString(), network.getNetworkHandle()));
            onNetworkChanged(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            Logging.m493d(NetworkMonitorAutoDetect.TAG, AbstractC10760Rg.A0X("handle: ", network.getNetworkHandle(), " link properties changed"));
            onNetworkChanged(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Network handle: ");
            sbA0k.append(network.getNetworkHandle());
            sbA0k.append(", ");
            AnonymousClass001.A1H(sbA0k, network);
            sbA0k.append(" is about to lose in ");
            sbA0k.append(i);
            Logging.m493d(NetworkMonitorAutoDetect.TAG, AnonymousClass001.A0e("ms", sbA0k));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Network handle: ");
            sbA0k.append(network.getNetworkHandle());
            sbA0k.append(", ");
            AnonymousClass001.A1H(sbA0k, network);
            AbstractC165627oS.A1T(" is disconnected", NetworkMonitorAutoDetect.TAG, sbA0k);
            synchronized (this.availableNetworks) {
                this.availableNetworks.remove(network);
            }
            NetworkMonitorAutoDetect.this.observer.onNetworkDisconnect(network.getNetworkHandle());
        }
    }

    public class WifiDirectManagerDelegate extends BroadcastReceiver {
        public static final int WIFI_P2P_NETWORK_HANDLE = 0;
        public final Context context;
        public final NetworkChangeDetector.Observer observer;
        public NetworkChangeDetector.NetworkInformation wifiP2pNetworkInfo;

        public WifiDirectManagerDelegate(NetworkChangeDetector.Observer observer, Context context) {
            this.context = context;
            this.observer = observer;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.p2p.STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            context.registerReceiver(this, intentFilter);
            if (Build.VERSION.SDK_INT > 28) {
                WifiP2pManager wifiP2pManager = (WifiP2pManager) context.getSystemService("wifip2p");
                wifiP2pManager.requestGroupInfo(wifiP2pManager.initialize(context, context.getMainLooper(), null), new WifiP2pManager.GroupInfoListener() { // from class: org.webrtc.NetworkMonitorAutoDetect$WifiDirectManagerDelegate$$ExternalSyntheticLambda0
                    @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                    public final void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
                        this.f$0.m499x61cecc50(wifiP2pGroup);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: onWifiP2pGroupChange, reason: merged with bridge method [inline-methods] */
        public void m499x61cecc50(WifiP2pGroup wifiP2pGroup) {
            if (wifiP2pGroup == null || wifiP2pGroup.getInterface() == null) {
                return;
            }
            try {
                ArrayList list = Collections.list(NetworkInterface.getByName(wifiP2pGroup.getInterface()).getInetAddresses());
                NetworkChangeDetector.IPAddress[] iPAddressArr = new NetworkChangeDetector.IPAddress[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    iPAddressArr[i] = new NetworkChangeDetector.IPAddress(((InetAddress) list.get(i)).getAddress());
                }
                NetworkChangeDetector.NetworkInformation networkInformation = new NetworkChangeDetector.NetworkInformation(wifiP2pGroup.getInterface(), NetworkChangeDetector.ConnectionType.CONNECTION_WIFI, NetworkChangeDetector.ConnectionType.CONNECTION_NONE, 0L, iPAddressArr);
                this.wifiP2pNetworkInfo = networkInformation;
                this.observer.onNetworkConnect(networkInformation);
            } catch (SocketException e) {
                Logging.m495e(NetworkMonitorAutoDetect.TAG, "Unable to get WifiP2p network interface", e);
            }
        }

        private void onWifiP2pStateChange(int i) {
            if (i == 1) {
                this.wifiP2pNetworkInfo = null;
                this.observer.onNetworkDisconnect(0L);
            }
        }

        public List getActiveNetworkList() {
            NetworkChangeDetector.NetworkInformation networkInformation = this.wifiP2pNetworkInfo;
            return networkInformation != null ? Collections.singletonList(networkInformation) : Collections.emptyList();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iA01 = C0DX.A01(-637725672);
            if ("android.net.wifi.p2p.CONNECTION_STATE_CHANGE".equals(intent.getAction())) {
                m499x61cecc50((WifiP2pGroup) intent.getParcelableExtra("p2pGroupInfo"));
            } else if ("android.net.wifi.p2p.STATE_CHANGED".equals(intent.getAction())) {
                onWifiP2pStateChange(intent.getIntExtra("wifi_p2p_state", 0));
            }
            C0DX.A0D(109953860, iA01, intent);
        }

        public void release() {
            this.context.unregisterReceiver(this);
        }
    }

    public NetworkMonitorAutoDetect(NetworkChangeDetector.Observer observer, Context context) {
        HashSet hashSet = new HashSet();
        this.availableNetworks = hashSet;
        this.observer = observer;
        this.context = context;
        ConnectivityManagerDelegate connectivityManagerDelegate = new ConnectivityManagerDelegate(context, hashSet, ((NetworkMonitor.C05142) observer).val$fieldTrialsString);
        this.connectivityManagerDelegate = connectivityManagerDelegate;
        this.wifiManagerDelegate = new WifiManagerDelegate(context);
        NetworkState networkState = connectivityManagerDelegate.getNetworkState();
        this.connectionType = getConnectionType(networkState);
        this.wifiSSID = getWifiSSID(networkState);
        this.intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (includeWifiDirect) {
            this.wifiDirectManagerDelegate = new WifiDirectManagerDelegate(observer, context);
        }
        registerReceiver();
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (!this.connectivityManagerDelegate.supportNetworkCallback()) {
            this.mobileNetworkCallback = null;
            this.allNetworkCallback = null;
            return;
        }
        ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback();
        try {
            this.connectivityManagerDelegate.requestMobileNetwork(networkCallback2);
            networkCallback = networkCallback2;
        } catch (SecurityException unused) {
            Logging.m497w(TAG, "Unable to obtain permission to request a cellular network.");
        }
        this.mobileNetworkCallback = networkCallback;
        SimpleNetworkCallback simpleNetworkCallback = new SimpleNetworkCallback(this.availableNetworks);
        this.allNetworkCallback = simpleNetworkCallback;
        this.connectivityManagerDelegate.registerNetworkCallback(simpleNetworkCallback);
    }

    public static /* synthetic */ NetworkChangeDetector.ConnectionType access$400(NetworkState networkState) {
        return networkState.type != 17 ? NetworkChangeDetector.ConnectionType.CONNECTION_NONE : getUnderlyingConnectionTypeForVpn(networkState);
    }

    private void connectionTypeChanged(NetworkState networkState) {
        NetworkChangeDetector.ConnectionType connectionType = getConnectionType(networkState);
        String wifiSSID = getWifiSSID(networkState);
        if (connectionType == this.connectionType && wifiSSID.equals(this.wifiSSID)) {
            return;
        }
        this.connectionType = connectionType;
        this.wifiSSID = wifiSSID;
        Logging.m493d(TAG, AnonymousClass001.A0Z(connectionType, "Network connectivity changed, type is: ", AnonymousClass001.A0k()));
        this.observer.onConnectionTypeChanged(connectionType);
    }

    public static NetworkChangeDetector.ConnectionType getConnectionType(NetworkState networkState) {
        return getConnectionType(networkState.connected, networkState.type, networkState.subtype);
    }

    public static NetworkChangeDetector.ConnectionType getUnderlyingConnectionTypeForVpn(NetworkState networkState) {
        return networkState.type != 17 ? NetworkChangeDetector.ConnectionType.CONNECTION_NONE : getConnectionType(networkState.connected, networkState.underlyingNetworkTypeForVpn, networkState.underlyingNetworkSubtypeForVpn);
    }

    private String getWifiSSID(NetworkState networkState) {
        return getConnectionType(networkState) != NetworkChangeDetector.ConnectionType.CONNECTION_WIFI ? "" : this.wifiManagerDelegate.getWifiSSID();
    }

    public static long networkToNetId(Network network) {
        return network.getNetworkHandle();
    }

    private void registerReceiver() {
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        this.context.registerReceiver(this, this.intentFilter);
    }

    public static void setIncludeWifiDirect(boolean z) {
        includeWifiDirect = z;
    }

    private void unregisterReceiver() {
        if (this.isRegistered) {
            this.isRegistered = false;
            this.context.unregisterReceiver(this);
        }
    }

    @Override // org.webrtc.NetworkChangeDetector
    public void destroy() {
        ConnectivityManager.NetworkCallback networkCallback = this.allNetworkCallback;
        if (networkCallback != null) {
            this.connectivityManagerDelegate.releaseCallback(networkCallback);
        }
        ConnectivityManager.NetworkCallback networkCallback2 = this.mobileNetworkCallback;
        if (networkCallback2 != null) {
            this.connectivityManagerDelegate.releaseCallback(networkCallback2);
        }
        WifiDirectManagerDelegate wifiDirectManagerDelegate = this.wifiDirectManagerDelegate;
        if (wifiDirectManagerDelegate != null) {
            wifiDirectManagerDelegate.release();
        }
        unregisterReceiver();
    }

    @Override // org.webrtc.NetworkChangeDetector
    public List getActiveNetworkList() {
        List activeNetworkList = this.connectivityManagerDelegate.getActiveNetworkList();
        if (activeNetworkList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(activeNetworkList);
        WifiDirectManagerDelegate wifiDirectManagerDelegate = this.wifiDirectManagerDelegate;
        if (wifiDirectManagerDelegate == null) {
            return arrayList;
        }
        arrayList.addAll(wifiDirectManagerDelegate.getActiveNetworkList());
        return arrayList;
    }

    @Override // org.webrtc.NetworkChangeDetector
    public NetworkChangeDetector.ConnectionType getCurrentConnectionType() {
        return getConnectionType(this.connectivityManagerDelegate.getNetworkState());
    }

    public NetworkState getCurrentNetworkState() {
        return this.connectivityManagerDelegate.getNetworkState();
    }

    public long getDefaultNetId() {
        return this.connectivityManagerDelegate.getDefaultNetId();
    }

    public boolean isReceiverRegisteredForTesting() {
        return this.isRegistered;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-1282974911);
        NetworkState networkState = this.connectivityManagerDelegate.getNetworkState();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            connectionTypeChanged(networkState);
        }
        C0DX.A0D(-1952484097, iA01, intent);
    }

    public void setConnectivityManagerDelegateForTests(ConnectivityManagerDelegate connectivityManagerDelegate) {
        this.connectivityManagerDelegate = connectivityManagerDelegate;
    }

    public void setWifiManagerDelegateForTests(WifiManagerDelegate wifiManagerDelegate) {
        this.wifiManagerDelegate = wifiManagerDelegate;
    }

    @Override // org.webrtc.NetworkChangeDetector
    public boolean supportNetworkCallback() {
        return this.connectivityManagerDelegate.supportNetworkCallback();
    }

    public class ConnectivityManagerDelegate {
        public final Set availableNetworks;
        public final C185868oo connectivityManager;
        public final boolean getAllNetworksFromCache;
        public final boolean includeOtherUidNetworks;
        public final boolean requestVPN;

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ConnectivityManagerDelegate(Context context, Set set, String str) {
            C24750yX.A0G(context, 0);
            String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36886360254056103L);
            C24750yX.A0C(strBGD);
            String str2 = Build.DEVICE;
            C185868oo c185868oo = null;
            if (strBGD.length() == 0) {
                if (AbstractC185858on.A00 == null) {
                    Object systemService = context.getSystemService("connectivity");
                    AbstractC185858on.A00 = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                }
                c185868oo = new C185868oo();
            } else {
                if (str2 == null) {
                    C24750yX.A0F(str2);
                }
                if (str2.length() != 0 && new C03L(strBGD).A07(str2)) {
                    C18960nH.A0O("ConnectivityManagerProxy.Factory", "%s: ConnectivityManagerProxy disabled for device type %s", NetworkMonitorAutoDetect.TAG, str2);
                }
            }
            this(c185868oo, set, str);
        }

        public static boolean checkFieldTrial(String str, String str2, boolean z) {
            if (str.contains(AbstractC10760Rg.A0Z(str2, ":true"))) {
                return true;
            }
            if (str.contains(AbstractC10760Rg.A0Z(str2, ":false"))) {
                return false;
            }
            return z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public NetworkChangeDetector.NetworkInformation networkToInfo(Network network) {
            StringBuilder sbA0k;
            String str;
            if (network == null || this.connectivityManager == null) {
                return null;
            }
            ConnectivityManager connectivityManager = AbstractC185858on.A00;
            if (connectivityManager == null) {
                C24750yX.A0K(connectivityManager, "null cannot be cast to non-null type android.net.ConnectivityManager");
                throw C0RU.createAndThrow();
            }
            LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
            if (linkProperties == null) {
                sbA0k = AnonymousClass001.A0k();
                str = "Detected unknown network: ";
            } else {
                if (linkProperties.getInterfaceName() != null) {
                    NetworkState networkState = getNetworkState(network);
                    NetworkChangeDetector.ConnectionType connectionType = NetworkMonitorAutoDetect.getConnectionType(networkState);
                    if (connectionType == NetworkChangeDetector.ConnectionType.CONNECTION_NONE) {
                        Logging.m493d(NetworkMonitorAutoDetect.TAG, AbstractC10760Rg.A0k("Network ", network.toString(), " is disconnected"));
                        return null;
                    }
                    if (connectionType == NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN || connectionType == NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("Network ");
                        AnonymousClass001.A1H(sbA0n, network);
                        sbA0n.append(" connection type is ");
                        sbA0n.append(connectionType);
                        sbA0n.append(" because it has type ");
                        sbA0n.append(networkState.type);
                        sbA0n.append(" and subtype ");
                        Logging.m493d(NetworkMonitorAutoDetect.TAG, AbstractC93734aB.A1A(sbA0n, networkState.subtype));
                    }
                    return new NetworkChangeDetector.NetworkInformation(linkProperties.getInterfaceName(), connectionType, networkState.type != 17 ? NetworkChangeDetector.ConnectionType.CONNECTION_NONE : NetworkMonitorAutoDetect.getUnderlyingConnectionTypeForVpn(networkState), network.getNetworkHandle(), getIPAddresses(linkProperties));
                }
                sbA0k = AnonymousClass001.A0k();
                str = "Null interface name for network ";
            }
            sbA0k.append(str);
            AnonymousClass001.A1H(sbA0k, network);
            Logging.m497w(NetworkMonitorAutoDetect.TAG, sbA0k.toString());
            return null;
        }

        public NetworkRequest createNetworkRequest() {
            NetworkRequest.Builder builderAddCapability = new NetworkRequest.Builder().addCapability(12);
            if (this.requestVPN) {
                builderAddCapability.removeCapability(15);
            }
            if (Build.VERSION.SDK_INT >= 31 && this.includeOtherUidNetworks) {
                builderAddCapability.setIncludeOtherUidNetworks(true);
            }
            return builderAddCapability.build();
        }

        public List getActiveNetworkList() {
            if (!supportNetworkCallback()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Network network : getAllNetworks()) {
                NetworkChangeDetector.NetworkInformation networkInformationNetworkToInfo = networkToInfo(network);
                if (networkInformationNetworkToInfo != null) {
                    arrayList.add(networkInformationNetworkToInfo);
                }
            }
            return arrayList;
        }

        public Network[] getAllNetworks() {
            Network[] networkArr;
            if (this.connectivityManager == null) {
                return new Network[0];
            }
            if (supportNetworkCallback() && this.getAllNetworksFromCache) {
                synchronized (this.availableNetworks) {
                    networkArr = (Network[]) this.availableNetworks.toArray(new Network[0]);
                }
                return networkArr;
            }
            ConnectivityManager connectivityManager = AbstractC185858on.A00;
            if (connectivityManager != null) {
                return connectivityManager.getAllNetworks();
            }
            C24750yX.A0K(connectivityManager, "null cannot be cast to non-null type android.net.ConnectivityManager");
            throw C0RU.createAndThrow();
        }

        public long getDefaultNetId() {
            if (supportNetworkCallback()) {
                ConnectivityManager connectivityManager = AbstractC185858on.A00;
                if (connectivityManager == null) {
                    C24750yX.A0K(connectivityManager, "null cannot be cast to non-null type android.net.ConnectivityManager");
                } else {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        long networkHandle = -1;
                        for (Network network : getAllNetworks()) {
                            if (hasInternetCapability(network)) {
                                ConnectivityManager connectivityManager2 = AbstractC185858on.A00;
                                if (connectivityManager2 == null) {
                                    C24750yX.A0K(connectivityManager2, "null cannot be cast to non-null type android.net.ConnectivityManager");
                                } else {
                                    NetworkInfo networkInfo = connectivityManager2.getNetworkInfo(network);
                                    if (networkInfo != null && networkInfo.getType() == activeNetworkInfo.getType()) {
                                        if (networkHandle != -1) {
                                            throw AnonymousClass001.A0T("Multiple connected networks of same type are not supported.");
                                        }
                                        networkHandle = network.getNetworkHandle();
                                    }
                                }
                            }
                        }
                        return networkHandle;
                    }
                }
                throw C0RU.createAndThrow();
            }
            return -1L;
        }

        public NetworkChangeDetector.IPAddress[] getIPAddresses(LinkProperties linkProperties) {
            NetworkChangeDetector.IPAddress[] iPAddressArr = new NetworkChangeDetector.IPAddress[linkProperties.getLinkAddresses().size()];
            Iterator<LinkAddress> it = linkProperties.getLinkAddresses().iterator();
            int i = 0;
            while (it.hasNext()) {
                iPAddressArr[i] = new NetworkChangeDetector.IPAddress(it.next().getAddress().getAddress());
                i++;
            }
            return iPAddressArr;
        }

        public NetworkState getNetworkState(Network network) {
            boolean zIsConnected;
            int type;
            int subtype;
            if (network != null && this.connectivityManager != null) {
                ConnectivityManager connectivityManager = AbstractC185858on.A00;
                if (connectivityManager != null) {
                    NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                    if (networkInfo == null) {
                        Logging.m497w(NetworkMonitorAutoDetect.TAG, AbstractC10760Rg.A0Z("Couldn't retrieve information from network ", network.toString()));
                    } else {
                        if (networkInfo.getType() == 17) {
                            if (networkInfo.getType() == 17) {
                                connectivityManager = AbstractC185858on.A00;
                                if (connectivityManager != null) {
                                    if (network.equals(connectivityManager.getActiveNetwork())) {
                                        connectivityManager = AbstractC185858on.A00;
                                        if (connectivityManager != null) {
                                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                            if (activeNetworkInfo != null && activeNetworkInfo.getType() != 17) {
                                                zIsConnected = networkInfo.isConnected();
                                                type = activeNetworkInfo.getType();
                                                subtype = activeNetworkInfo.getSubtype();
                                                return new NetworkState(zIsConnected, 17, -1, type, subtype);
                                            }
                                        }
                                    }
                                    return new NetworkState(networkInfo.isConnected(), 17, -1, -1, -1);
                                }
                            }
                            return getNetworkState(networkInfo);
                        }
                        connectivityManager = AbstractC185858on.A00;
                        if (connectivityManager != null) {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                                zIsConnected = networkInfo.isConnected();
                                type = networkInfo.getType();
                                subtype = networkInfo.getSubtype();
                                return new NetworkState(zIsConnected, 17, -1, type, subtype);
                            }
                            return getNetworkState(networkInfo);
                        }
                    }
                }
                C24750yX.A0K(connectivityManager, "null cannot be cast to non-null type android.net.ConnectivityManager");
                throw C0RU.createAndThrow();
            }
            return new NetworkState(false, -1, -1, -1, -1);
        }

        public boolean hasInternetCapability(Network network) {
            if (this.connectivityManager == null) {
                return false;
            }
            ConnectivityManager connectivityManager = AbstractC185858on.A00;
            if (connectivityManager == null) {
                C24750yX.A0K(connectivityManager, "null cannot be cast to non-null type android.net.ConnectivityManager");
                throw C0RU.createAndThrow();
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            return networkCapabilities != null && networkCapabilities.hasCapability(12);
        }

        public void registerNetworkCallback(ConnectivityManager.NetworkCallback networkCallback) {
            NetworkRequest networkRequestCreateNetworkRequest = createNetworkRequest();
            C24750yX.A0G(networkRequestCreateNetworkRequest, 0);
            C24750yX.A0G(networkCallback, 1);
            AbstractC185858on.A00(true);
            C185868oo.A00(new C186688qS(1, networkCallback, networkRequestCreateNetworkRequest));
        }

        public void releaseCallback(ConnectivityManager.NetworkCallback networkCallback) {
            if (supportNetworkCallback()) {
                Logging.m493d(NetworkMonitorAutoDetect.TAG, "Unregister network callback");
                C24750yX.A0G(networkCallback, 0);
                AbstractC185858on.A00(false);
                ConnectivityManager connectivityManager = AbstractC185858on.A00;
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
            }
        }

        public void requestMobileNetwork(ConnectivityManager.NetworkCallback networkCallback) {
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12).addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            C24750yX.A0G(networkRequestBuild, 0);
            C24750yX.A0G(networkCallback, 1);
            AbstractC185858on.A00(true);
            C185868oo.A00(new C186688qS(2, networkCallback, networkRequestBuild));
        }

        public boolean supportNetworkCallback() {
            return this.connectivityManager != null;
        }

        public ConnectivityManagerDelegate(C185868oo c185868oo, Set set, String str) {
            this.connectivityManager = c185868oo;
            this.availableNetworks = set;
            this.getAllNetworksFromCache = checkFieldTrial(str, "getAllNetworksFromCache", false);
            this.requestVPN = checkFieldTrial(str, "requestVPN", false);
            this.includeOtherUidNetworks = checkFieldTrial(str, "includeOtherUidNetworks", false);
        }

        private NetworkState getNetworkState(NetworkInfo networkInfo) {
            if (networkInfo != null && networkInfo.isConnected()) {
                return new NetworkState(true, networkInfo.getType(), networkInfo.getSubtype(), -1, -1);
            }
            return new NetworkState(false, -1, -1, -1, -1);
        }

        public NetworkState getNetworkState() {
            if (this.connectivityManager == null) {
                return new NetworkState(false, -1, -1, -1, -1);
            }
            ConnectivityManager connectivityManager = AbstractC185858on.A00;
            if (connectivityManager == null) {
                C24750yX.A0K(connectivityManager, "null cannot be cast to non-null type android.net.ConnectivityManager");
                throw C0RU.createAndThrow();
            }
            return getNetworkState(connectivityManager.getActiveNetworkInfo());
        }
    }

    public class WifiManagerDelegate {
        public final Context context;

        public WifiManagerDelegate(Context context) {
            this.context = context;
        }

        public String getWifiSSID() {
            WifiInfo wifiInfo;
            String ssid;
            Intent intentRegisterReceiver = this.context.registerReceiver(null, new IntentFilter("android.net.wifi.STATE_CHANGE"));
            return (intentRegisterReceiver == null || (wifiInfo = (WifiInfo) intentRegisterReceiver.getParcelableExtra("wifiInfo")) == null || (ssid = wifiInfo.getSSID()) == null) ? "" : ssid;
        }

        public WifiManagerDelegate() {
            this.context = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static NetworkChangeDetector.ConnectionType getConnectionType(boolean z, int i, int i2) {
        if (!z) {
            return NetworkChangeDetector.ConnectionType.CONNECTION_NONE;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 4 && i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 9) {
                                if (i != 17) {
                                    return NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN;
                                }
                                return NetworkChangeDetector.ConnectionType.CONNECTION_VPN;
                            }
                            return NetworkChangeDetector.ConnectionType.CONNECTION_ETHERNET;
                        }
                        return NetworkChangeDetector.ConnectionType.CONNECTION_BLUETOOTH;
                    }
                }
            } else {
                return NetworkChangeDetector.ConnectionType.CONNECTION_WIFI;
            }
        } else {
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return NetworkChangeDetector.ConnectionType.CONNECTION_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return NetworkChangeDetector.ConnectionType.CONNECTION_3G;
                case 13:
                case 18:
                    break;
                case 19:
                default:
                    return NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
                case 20:
                    return NetworkChangeDetector.ConnectionType.CONNECTION_5G;
            }
        }
        return NetworkChangeDetector.ConnectionType.CONNECTION_4G;
    }
}
